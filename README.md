# 📚 Wikipedia Web Test Automation

## 📋 Описание проекта

Проект автоматизированного тестирования веб-интерфейса русскоязычной версии Wikipedia (ru.wikipedia.org). 
Реализован с использованием современных практик и паттернов автоматизации тестирования.

### Охват тестирования
- ✅ Загрузка главной страницы
- ✅ Функционал поиска статей (с параметризацией)
- ✅ Навигация на случайную страницу
- ✅ Доступность элементов интерфейса

## 🛠 Технологический стек

| Технология | Версия | Назначение |
|------------|--------|------------|
| Java | 11+ | Язык программирования |
| Selenium WebDriver | 4.10.0 | Автоматизация браузера |
| TestNG | 7.8.0 | Фреймворк для тестирования |
| Maven | 3.x | Сборка и управление зависимостями |
| WebDriverManager | 5.6.2 | Автоматическое управление драйверами |

## 🏗 Архитектура проекта

```
test_HW/
├── src/
│   ├── main/java/ru/javabruse/
│   │   ├── pages/
│   │   │   └── WikipediaPage.java      # Page Object с PageFactory
│   │   └── utils/
│   │       └── WebDriverFactory.java   # Фабрика для создания WebDriver
│   └── test/java/ru/javabruse/web/
│       └── WikipediaTests.java         # Тестовые сценарии
├── pom.xml                              # Конфигурация Maven
└── README.md                            # Документация
```

### Паттерны проектирования
- **Page Object Model (POM)** - инкапсуляция логики страниц
- **Page Factory** - упрощенная инициализация элементов
- **Factory Pattern** - создание WebDriver
- **Fluent Interface** - цепочка вызовов методов

## 📦 Требования

### Обязательные компоненты
1. **JDK 11 или выше**
   ```bash
   java -version
   ```

2. **Apache Maven 3.x**
   ```bash
   mvn -version
   ```

3. **Google Chrome** (последняя версия)
   - WebDriverManager автоматически загрузит соответствующий ChromeDriver

## 🚀 Быстрый старт

### 1. Клонирование и переход в директорию
```bash
cd test_HW
```

### 2. Установка зависимостей
```bash
mvn clean install
```

### 3. Запуск всех тестов
```bash
mvn clean test
```

### 4. Запуск конкретного теста
```bash
mvn test -Dtest=WikipediaTests#testSearchFunctionality
```

### 5. Запуск с генерацией отчетов
```bash
mvn clean test
```
Отчеты будут доступны в: `target/surefire-reports/index.html`

## 📊 Структура тестов

### WikipediaTests.java

| Тест | Приоритет | Описание |
|------|-----------|----------|
| `testMainPageLoadsSuccessfully` | 1 | Проверка загрузки главной страницы |
| `testSearchFunctionality` | 2 | Проверка поиска (параметризованный) |
| `testRandomPageNavigation` | 3 | Проверка навигации на случайную страницу |
| `testSearchInputInteractivity` | 4 | Проверка доступности поля поиска |

### Параметризация тестов

Тест поиска использует `@DataProvider` для проверки нескольких запросов:
- Россия
- Java
- Selenium

## 🔧 Конфигурация

### WebDriverFactory

Настройки Chrome браузера:
- Полноэкранный режим
- Отключение уведомлений
- Разрешение cross-origin запросов
- Скрытие признаков автоматизации

### Таймауты
- Implicit Wait: 10 секунд
- Page Load Timeout: 30 секунд
- Explicit Wait: 15 секунд

## 📈 Отчеты о тестировании

После выполнения тестов генерируются отчеты:

1. **TestNG HTML отчет**
   - Путь: `target/surefire-reports/index.html`
   - Детальная информация о прохождении тестов

2. **Surefire XML отчеты**
   - Путь: `target/surefire-reports/*.xml`
   - Для интеграции с CI/CD

## 🐛 Отладка

### Просмотр логов
```bash
mvn test -X
```

### Запуск с подробным выводом TestNG
```bash
mvn test -Dverbose=true
```

## 📝 Лучшие практики

### Реализованные подходы
- ✅ Page Object Model для переиспользуемости кода
- ✅ Явные ожидания (Explicit Waits) вместо Thread.sleep()
- ✅ Параметризация тестов через DataProvider
- ✅ Fluent Interface для читаемости
- ✅ JavaDoc документация для всех методов
- ✅ Правильная очистка ресурсов в @AfterMethod
- ✅ Приоритизация тестов
- ✅ Информативные сообщения при ошибках





