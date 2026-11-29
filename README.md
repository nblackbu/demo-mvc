# demo-mvc

Учебный проект Spring Boot MVC (JavaRush / Урок 7+): продукты, Thymeleaf, MySQL, валидация и обработка ошибок.

## Запуск

1. Поднять MySQL (порт `3310`, пользователь/пароль `root`/`root`) или поправить `application.properties`.
2. При необходимости выполнить `scripts/init-mysql.sql`.
3. `./mvnw spring-boot:run` или запуск `DemoMvcApplication` из IDE.

Приложение: http://localhost:8080

## Структура

- `ProductController` / `HomeController` — MVC
- `GlobalExceptionHandler` — `@ControllerAdvice`
- Thymeleaf-шаблоны в `src/main/resources/templates`
- SQL: `scripts/init-mysql.sql`
