create table users (
    id bigserial primary key,
    username varchar(255) not null unique,
    email varchar(255) not null unique,
    password varchar(255) not null,
    first_name varchar(255),
    last_name varchar(255),
    phone varchar(255),
    role varchar(50) not null,
    created_at timestamp with time zone not null
);

create table category (
    id bigserial primary key,
    name varchar(255) not null unique,
    description varchar(255)
);

create table product (
    id bigserial primary key,
    name varchar(255) not null,
    description varchar(2000),
    price numeric(19, 2) not null,
    stock_quantity integer not null,
    image_url varchar(255),
    brand varchar(255),
    created_at timestamp with time zone not null,
    updated_at timestamp with time zone not null,
    category_id bigint not null references category(id)
);

create table cart (
    id bigserial primary key,
    user_id bigint not null unique references users(id),
    created_at timestamp with time zone not null,
    updated_at timestamp with time zone not null
);

create table cart_item (
    id bigserial primary key,
    quantity integer not null,
    cart_id bigint not null references cart(id) on delete cascade,
    product_id bigint not null references product(id)
);

create table orders (
    id bigserial primary key,
    user_id bigint not null references users(id),
    status varchar(50) not null,
    total_price numeric(19, 2) not null,
    delivery_address varchar(255) not null,
    created_at timestamp with time zone not null,
    updated_at timestamp with time zone not null
);

create table order_item (
    id bigserial primary key,
    order_id bigint not null references orders(id) on delete cascade,
    product_id bigint not null references product(id),
    quantity integer not null,
    price_at_purchase numeric(19, 2) not null
);

create table payment (
    id bigserial primary key,
    order_id bigint not null unique references orders(id),
    amount numeric(19, 2) not null,
    payment_method varchar(50) not null,
    payment_status varchar(50) not null,
    created_at timestamp with time zone not null
);

create table review (
    id bigserial primary key,
    user_id bigint not null references users(id),
    product_id bigint not null references product(id),
    rating integer not null,
    text varchar(1000),
    created_at timestamp with time zone not null
);
