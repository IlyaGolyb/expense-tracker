# Expense Tracker REST API

Backend-приложение для учета расходов, разработанное для портфолио. Реализует стандартный набор CRUD-операций через RESTful API с сохранением данных в реляционную базу данных.

## Стек технологий

* **Java 21**
* **Spring Boot**
* **Spring Data JPA / Hibernate**
* **H2 Database (In-Memory)**
* **Gradle**

## Эндпоинты API

* `GET /expenses` - получить список всех расходов
* `POST /expenses` - добавить новый расход
* `PUT /expenses/{id}` - обновить расход по ID
* `DELETE /expenses/{id}` - удалить расход по ID

## Как запустить

1. Клонировать репозиторий или открыть проект в IntelliJ IDEA.
2. Запустить главный класс `DemoApplication.java`.
3. Приложение будет доступно по адресу `http://localhost:8080`.

## Тесты

Запуск модульных тестов:
* `./gradlew test` (на Linux/MacOS) или `.\gradlew.bat test` (на Windows) - либо напрямую из IntelliJ IDEA.
