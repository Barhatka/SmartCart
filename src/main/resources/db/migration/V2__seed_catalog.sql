insert into category(name, description)
values
    ('Smartphones', 'Phones and mobile accessories'),
    ('Laptops', 'Portable computers');

insert into product(name, description, price, stock_quantity, image_url, brand, created_at, updated_at, category_id)
values
    ('Samsung Galaxy S25', 'Android smartphone', 79990.00, 12, '/images/phone-blue.svg', 'Samsung', now(), now(), 1),
    ('MacBook Air 13', 'Lightweight laptop', 129990.00, 5, '/images/laptop-silver.svg', 'Apple', now(), now(), 2),
    ('iPhone 16', 'Smartphone with iOS and OLED display', 99990.00, 8, '/images/phone-orange.svg', 'Apple', now(), now(), 1),
    ('Xiaomi 15', 'Fast Android smartphone with large battery', 64990.00, 15, '/images/phone-blue.svg', 'Xiaomi', now(), now(), 1),
    ('Google Pixel 10', 'Android smartphone with clean software', 89990.00, 7, '/images/phone-orange.svg', 'Google', now(), now(), 1),
    ('OnePlus 13', 'Flagship smartphone for gaming and photos', 74990.00, 9, '/images/phone-blue.svg', 'OnePlus', now(), now(), 1),
    ('Honor Magic 7', 'Smartphone with bright display and fast charging', 69990.00, 11, '/images/phone-orange.svg', 'Honor', now(), now(), 1),
    ('Realme GT 7', 'Affordable performance smartphone', 49990.00, 18, '/images/phone-blue.svg', 'Realme', now(), now(), 1),
    ('Nothing Phone 3', 'Smartphone with original design', 57990.00, 10, '/images/phone-orange.svg', 'Nothing', now(), now(), 1),
    ('Asus ROG Phone 9', 'Gaming smartphone with high refresh rate', 119990.00, 4, '/images/phone-blue.svg', 'Asus', now(), now(), 1),
    ('Lenovo ThinkPad X1 Carbon', 'Business ultrabook with durable body', 169990.00, 6, '/images/laptop-green.svg', 'Lenovo', now(), now(), 2),
    ('Dell XPS 13', 'Compact premium laptop', 149990.00, 5, '/images/laptop-silver.svg', 'Dell', now(), now(), 2),
    ('HP Spectre x360', 'Convertible laptop with touchscreen', 139990.00, 7, '/images/laptop-green.svg', 'HP', now(), now(), 2),
    ('Asus Zenbook 14', 'Light laptop for work and study', 109990.00, 12, '/images/laptop-silver.svg', 'Asus', now(), now(), 2),
    ('Acer Swift Go 14', 'Portable laptop with OLED display', 89990.00, 14, '/images/laptop-green.svg', 'Acer', now(), now(), 2),
    ('MSI Stealth 16', 'Gaming laptop with discrete graphics', 189990.00, 3, '/images/laptop-silver.svg', 'MSI', now(), now(), 2),
    ('Huawei MateBook 14', 'Laptop with metal body and sharp screen', 99990.00, 9, '/images/laptop-green.svg', 'Huawei', now(), now(), 2),
    ('Apple MacBook Pro 14', 'Professional laptop for development and design', 229990.00, 4, '/images/laptop-silver.svg', 'Apple', now(), now(), 2),
    ('Gigabyte Aero 16', 'Creator laptop with powerful hardware', 179990.00, 3, '/images/laptop-green.svg', 'Gigabyte', now(), now(), 2),
    ('Microsoft Surface Laptop 7', 'Thin Windows laptop with premium keyboard', 134990.00, 6, '/images/laptop-silver.svg', 'Microsoft', now(), now(), 2);
