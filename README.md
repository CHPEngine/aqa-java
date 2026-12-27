# QA Automation Project

## Используемый стек

| Технология | Назначение |
|---|---|
| **Java 21** | Язык разработки |
| **Maven** | Сборка и управление зависимостями |
| **Selenide** | UI-автоматизация (обёртка над Selenium WebDriver) |
| **Rest Assured** | API-автоматизация |
| **JUnit 5** | Тестовый фреймворк |
| **Allure Report** | Отчёты о тестах |
| **AssertJ + Hamcrest** | Fluent assertions |

Браузер: **Yandex Browser**. Cucumber не используется — тесты на чистом JUnit 5.

---

## Структура проекта

```
src/test/java/com/qa/
├── api/
│   ├── config/
│   │   └── ApiTestBase.java       # Настройка Rest Assured
│   ├── endpoints/
│   │   └── PetEndpoints.java      # Эндпоинты вынесены отдельно
│   ├── model/
│   │   └── PetStatus.java         # Enum статусов питомца (available/pending/sold)
│   └── tests/
│       └── PetApiTest.java        # GET + POST тесты Swagger PetStore API
│
└── ui/
    ├── config/
    │   └── UiTestBase.java        # Настройка Selenide + скриншоты
    ├── pages/
    │   ├── SberbankMainPage.java   # Главная страница СберБанка (Page Object)
    │   └── LoginPage.java          # Страница авторизации (Page Object)
    └── tests/
        └── SberbankAuthTest.java   # Полный сценарий авторизации СберБанк
```

### Page Object Model
- Каждый экран — отдельный класс (`*Page`)
- Локаторы инкапсулированы внутри страниц
- Тесты оперируют действиями, а не селекторами напрямую

---

## Запуск тестов

### Все тесты

```bash
mvn clean test
```

### Только UI

```bash
mvn clean test -Dtest=SberbankAuthTest
```

### Только API

```bash
mvn clean test -Dtest=PetApiTest
```

### Другой URL для API

```bash
mvn clean test -Dapi.baseUrl=https://your-api-host.com
```

---

## Allure Report

```bash
mvn clean test
allure serve target/allure-results
```

Или через Maven-плагин:

```bash
mvn allure:serve
```
