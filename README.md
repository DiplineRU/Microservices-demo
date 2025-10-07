
# 🧩 Microservices Demo (Spring Cloud)

## 📘 Описание проекта
Этот проект — демонстрация микросервисной архитектуры на **Spring Boot** и **Spring Cloud**.

Приложение состоит из нескольких независимых микросервисов, которые взаимодействуют между собой через **Eureka Discovery Server** и маршрутизируются через **API Gateway**.

Каждый микросервис имеет собственную базу данных (MySQL) и реализует CRUD-операции.

---

## ⚙️ Используемые технологии

| Технология | Назначение |
|-------------|------------|
| **Java 17** | Основной язык проекта |
| **Spring Boot 3.5.6** | Фреймворк для разработки микросервисов |
| **Spring Cloud 2023.0.3** | Инфраструктура микросервисов (Config, Eureka, Gateway) |
| **Spring Cloud Config** | Централизованное управление конфигурацией |
| **Spring Cloud Netflix Eureka** | Регистрация и обнаружение микросервисов |
| **Spring Cloud Gateway** | API Gateway для маршрутизации запросов |
| **Spring Boot Actuator** | Мониторинг и метрики сервисов |
| **Spring Data JPA (MySQL)** | Работа с базой данных |
| **Lombok** | Упрощение кода моделей и сервисов |

---

## 🏗️ Архитектура микросервисов

```
                   ┌─────────────────────┐
                   │  Config Server      │
                   │  (порт 8888)        │
                   └─────────┬───────────┘
                             │
                             ▼
 ┌──────────────────────┐       ┌──────────────────────┐
 │   Eureka Server      │ <---->│   API Gateway        │
 │  (service-discovery) │       │ (порт 8080)          │
 └──────────┬───────────┘       └─────────┬────────────┘
            │                              │
            │                              │
   ┌────────▼────────┐       ┌─────────────▼─────────────┐
   │  user-service   │       │  product-service          │
   │  (порт 8081)    │       │  (порт 8082)              │
   └────────┬────────┘       └─────────────┬─────────────┘
            │                              │
            └──────────────┬───────────────┘
                           ▼
                  ┌───────────────────────┐
                  │   order-service       │
                  │   (порт 8083)         │
                  └───────────────────────┘
```

---

## 📦 Модули проекта

| Модуль | Назначение | Порт |
|--------|-------------|------|
| **config-server** | Центральный сервер конфигурации (Spring Cloud Config) | `8888` |
| **service-discovery** | Eureka Server для регистрации сервисов | `8761` |
| **api-gateway** | Шлюз для маршрутизации API | `8080` |
| **user-service** | CRUD сервис пользователей | `8081` |
| **product-service** | CRUD сервис товаров | `8082` |
| **order-service** | CRUD сервис заказов | `8083` |

---

## 🧩 Описание микросервисов

### 1. Config Server
- Располагается в модуле `config-server`
- Отвечает за централизованную конфигурацию
- Поднимается на порту **8888**
- Активируется аннотацией:
  ```java
  @EnableConfigServer
  ```

---

### 2. Service Discovery (Eureka Server)
- Располагается в модуле `service-discovery`
- Поднимается на порту **8761**
- Панель Eureka доступна по адресу:
  ```
  http://localhost:8761
  ```
- Содержит CRUD API для тестирования (`ServiceInfo`):
    - `GET /services` — получить все записи
    - `POST /services` — создать запись
    - `GET /services/{id}` — получить запись
    - `PUT /services/{id}` — обновить запись
    - `DELETE /services/{id}` — удалить запись

---

### 3. API Gateway
- Располагается в модуле `api-gateway`
- Маршрутизирует запросы к микросервисам через Eureka:
  ```yaml
  spring:
    cloud:
      gateway:
        discovery:
          locator:
            enabled: true
  ```
- Пример маршрута:
  ```
  http://localhost:8080/user-service/users
  ```

---

### 4. User Service
- Отвечает за управление пользователями.
- CRUD API:
    - `GET /users` — получить всех пользователей
    - `POST /users` — создать пользователя
    - `GET /users/{id}` — получить по ID
    - `PUT /users/{id}` — обновить пользователя
    - `DELETE /users/{id}` — удалить пользователя

---

### 5. Product Service
- Управляет товарами.
- CRUD API:
    - `GET /products` — получить все товары
    - `POST /products` — создать товар
    - `GET /products/{id}` — получить по ID
    - `PUT /products/{id}` — обновить товар
    - `DELETE /products/{id}` — удалить товар

---

### 6. Order Service
- Управляет заказами.
- CRUD API:
    - `GET /orders` — получить все заказы
    - `POST /orders` — создать заказ
    - `GET /orders/{id}` — получить по ID
    - `PUT /orders/{id}` — обновить заказ
    - `DELETE /orders/{id}` — удалить заказ

---

## 🔧 Сборка и запуск

### 🧱 1. Сборка проекта
```bash
mvn clean install
```

### 🚀 2. Запуск поочередно

1️⃣ Запустить **Config Server**
```bash
cd config-server
mvn spring-boot:run
```

2️⃣ Запустить **Service Discovery**
```bash
cd service-discovery
mvn spring-boot:run
```

3️⃣ Запустить **API Gateway**
```bash
cd api-gateway
mvn spring-boot:run
```

4️⃣ Запустить микросервисы:
```bash
cd user-service && mvn spring-boot:run
cd product-service && mvn spring-boot:run
cd order-service && mvn spring-boot:run
```

---

## 📊 Мониторинг и метрики
Каждый микросервис имеет Actuator:
```
GET /actuator/health
GET /actuator/info
```

---

## 🧠 Полезные ссылки

| Назначение | URL |
|-------------|-----|
| **Eureka Dashboard** | [http://localhost:8761](http://localhost:8761) |
| **API Gateway (через Discovery)** | [http://localhost:8080/user-service/users](http://localhost:8080/user-service/users) |
| **User Service** | [http://localhost:8081/users](http://localhost:8081/users) |
| **Product Service** | [http://localhost:8082/products](http://localhost:8082/products) |
| **Order Service** | [http://localhost:8083/orders](http://localhost:8083/orders) |

---

## ✅ Статус выполнения требований

| Требование | Статус       |
|-------------|--------------|
| Минимум 3 микросервиса | ✅ 6 сервисов |
| Spring Cloud Config | ✅ Настроен   |
| Eureka Discovery | ✅ Настроен   |
| API Gateway | ✅ Настроен   |
| Мониторинг и логирование (Actuator) | ✅ Настроен   |
| Документация API | ✅ Настроен   |

---
## 📚 Swagger UI для каждого микросервиса

Swagger UI для каждого сервиса доступен по следующим URL:

- **user-service**: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)
- **product-service**: [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)
- **order-service**: [http://localhost:8083/swagger-ui.html](http://localhost:8083/swagger-ui.html)

---


## 📄 Автор
**Gulyan Artem**  
Microservices Demo — учебный проект с архитектурой Spring Cloud.
