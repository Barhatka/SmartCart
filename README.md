# SmartCart

REST API интернет-магазина электроники на Java 25 и Spring Boot 4.

## Возможности

- экран магазина в браузере;
- регистрация и вход пользователей;
- JWT-авторизация;
- роли `USER` и `ADMIN`;
- CRUD для категорий и товаров;
- корзина пользователя;
- оформление заказа из корзины;
- оплата заказа;
- отзывы на товары;
- Flyway-миграции;
- логирование HTTP-запросов;
- Actuator;
- unit и интеграционные тесты.

## Сущности

`User`, `Category`, `Product`, `Cart`, `CartItem`, `Order`, `OrderItem`, `Payment`, `Review`.

## Запуск

Создать базу PostgreSQL:

```sql
create database smartcart;
```

Запустить приложение:

```bash
mvn spring-boot:run
```

Администратор создается автоматически:

```text
login: admin
password: admin123
```

## Примеры запросов

Регистрация:

```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "user",
  "email": "user@example.com",
  "password": "password",
  "firstName": "Ivan",
  "lastName": "Ivanov",
  "phone": "+79990000000"
}
```

Вход:

```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

После входа передавать токен:

```text
Authorization: Bearer <token>
```

Тесты:

```bash
mvn test
```

## Экран магазина

После запуска открыть:

```text
http://localhost:8080
```
