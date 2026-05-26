const state = {
    token: localStorage.getItem("smartcartToken"),
    username: localStorage.getItem("smartcartUsername") || "",
    categories: [],
    products: []
};

const productsEl = document.querySelector("#products");
const categoryFilter = document.querySelector("#categoryFilter");
const userBadge = document.querySelector("#userBadge");
const logoutButton = document.querySelector("#logoutButton");
const loginTab = document.querySelector("#loginTab");
const registerTab = document.querySelector("#registerTab");
const loginForm = document.querySelector("#loginForm");
const registerForm = document.querySelector("#registerForm");
const cartItems = document.querySelector("#cartItems");
const cartCount = document.querySelector("#cartCount");
const orderButton = document.querySelector("#orderButton");
const deliveryAddress = document.querySelector("#deliveryAddress");
const message = document.querySelector("#message");

function authHeaders() {
    return state.token ? { Authorization: `Bearer ${state.token}` } : {};
}

async function api(path, options = {}) {
    const response = await fetch(path, {
        ...options,
        headers: {
            "Content-Type": "application/json",
            ...authHeaders(),
            ...(options.headers || {})
        }
    });

    if (!response.ok) {
        const body = await response.json().catch(() => ({}));
        throw new Error(body.error || `Ошибка ${response.status}`);
    }

    if (response.status === 204) {
        return null;
    }
    return response.json();
}

function money(value) {
    return new Intl.NumberFormat("ru-RU", {
        style: "currency",
        currency: "RUB",
        maximumFractionDigits: 0
    }).format(value);
}

function setMessage(text) {
    message.textContent = text;
}

function updateAuthUi() {
    userBadge.textContent = state.token ? state.username : "Гость";
    logoutButton.classList.toggle("hidden", !state.token);
    orderButton.disabled = !state.token;
}

function renderProducts() {
    const categoryId = categoryFilter.value;
    const products = categoryId
        ? state.products.filter(product => String(product.category.id) === categoryId)
        : state.products;

    productsEl.innerHTML = products.map(product => {
        const initials = product.name.split(/\s+/).slice(0, 2).map(part => part[0]).join("");
        const art = product.imageUrl
            ? `<img class="product-image" src="${product.imageUrl}" alt="${product.name}">`
            : initials;
        return `
            <article class="product-card">
                <div class="product-art">${art}</div>
                <div class="product-body">
                    <div>
                        <div class="product-title">${product.name}</div>
                        <p class="product-meta">${product.brand || "SmartCart"} · ${product.category.name}</p>
                    </div>
                    <p class="product-meta">${product.description || "Описание товара"}</p>
                    <div class="price-row">
                        <span class="price">${money(product.price)}</span>
                        <button type="button" data-product="${product.id}">В корзину</button>
                    </div>
                </div>
            </article>
        `;
    }).join("");
}

function renderCategories() {
    categoryFilter.innerHTML = `<option value="">Все категории</option>` + state.categories
        .map(category => `<option value="${category.id}">${category.name}</option>`)
        .join("");
}

function renderCart(cart) {
    const items = cart.items || [];
    cartCount.textContent = items.reduce((sum, item) => sum + item.quantity, 0);

    if (!items.length) {
        cartItems.className = "cart-list empty";
        cartItems.textContent = "Корзина пустая";
        return;
    }

    cartItems.className = "cart-list";
    cartItems.innerHTML = items.map(item => `
        <div class="cart-item">
            <div>
                <strong>${item.product.name}</strong>
                <span>${item.quantity} шт. · ${money(item.product.price * item.quantity)}</span>
            </div>
            <button type="button" data-remove="${item.id}">×</button>
        </div>
    `).join("");
}

async function loadCatalog() {
    state.categories = await api("/api/categories");
    state.products = await api("/api/products");
    renderCategories();
    renderProducts();
}

async function loadCart() {
    if (!state.token) {
        cartCount.textContent = "0";
        cartItems.className = "cart-list empty";
        cartItems.textContent = "Войдите, чтобы открыть корзину";
        return;
    }
    renderCart(await api("/api/cart"));
}

function saveAuth(token, username) {
    state.token = token;
    state.username = username;
    localStorage.setItem("smartcartToken", token);
    localStorage.setItem("smartcartUsername", username);
    updateAuthUi();
}

loginTab.addEventListener("click", () => {
    loginTab.classList.add("active");
    registerTab.classList.remove("active");
    loginForm.classList.remove("hidden");
    registerForm.classList.add("hidden");
});

registerTab.addEventListener("click", () => {
    registerTab.classList.add("active");
    loginTab.classList.remove("active");
    registerForm.classList.remove("hidden");
    loginForm.classList.add("hidden");
});

loginForm.addEventListener("submit", async event => {
    event.preventDefault();
    const data = Object.fromEntries(new FormData(loginForm).entries());
    try {
        const result = await api("/api/auth/login", {
            method: "POST",
            body: JSON.stringify(data)
        });
        saveAuth(result.token, data.username);
        await loadCart();
        setMessage("Вы вошли в магазин");
    } catch (error) {
        setMessage(error.message);
    }
});

registerForm.addEventListener("submit", async event => {
    event.preventDefault();
    const data = Object.fromEntries(new FormData(registerForm).entries());
    try {
        const result = await api("/api/auth/register", {
            method: "POST",
            body: JSON.stringify(data)
        });
        saveAuth(result.token, data.username);
        await loadCart();
        setMessage("Аккаунт создан");
    } catch (error) {
        setMessage(error.message);
    }
});

logoutButton.addEventListener("click", () => {
    localStorage.removeItem("smartcartToken");
    localStorage.removeItem("smartcartUsername");
    state.token = "";
    state.username = "";
    updateAuthUi();
    loadCart();
    setMessage("Вы вышли из аккаунта");
});

categoryFilter.addEventListener("change", renderProducts);

productsEl.addEventListener("click", async event => {
    const button = event.target.closest("[data-product]");
    if (!button) {
        return;
    }
    if (!state.token) {
        setMessage("Сначала войдите в аккаунт");
        return;
    }
    try {
        await api("/api/cart/items", {
            method: "POST",
            body: JSON.stringify({ productId: Number(button.dataset.product), quantity: 1 })
        });
        await loadCart();
        setMessage("Товар добавлен в корзину");
    } catch (error) {
        setMessage(error.message);
    }
});

cartItems.addEventListener("click", async event => {
    const button = event.target.closest("[data-remove]");
    if (!button) {
        return;
    }
    try {
        await api(`/api/cart/items/${button.dataset.remove}`, { method: "DELETE" });
        await loadCart();
        setMessage("Товар удалён");
    } catch (error) {
        setMessage(error.message);
    }
});

orderButton.addEventListener("click", async () => {
    try {
        const order = await api("/api/orders", {
            method: "POST",
            body: JSON.stringify({ deliveryAddress: deliveryAddress.value })
        });
        await loadCart();
        setMessage(`Заказ #${order.id} оформлен на ${money(order.totalPrice)}`);
    } catch (error) {
        setMessage(error.message);
    }
});

updateAuthUi();
loadCatalog().then(loadCart).catch(error => setMessage(error.message));
