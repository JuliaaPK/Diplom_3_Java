# Учебный проект "Автоматизация тестирования UI сервиса StellarBurgers"

## Описание проекта
Реализованы автотесты UI учебного сервиса StellarBurgers.

Команда для отображения отчета Allure - mvn allure:serve

Команда для запуска тестов в разных браузерах - mvn -Dbrowser=название_браузера

## Описание классов с тестами
* RedirectToConstructorSectionTest - переходы по разделам Конструктора 
* RedirectToPagesTest - переходы по разделам сервиса Stellar Burgers
* RegistrationTest - регистрация пользователя
* SignInTest - авторизация пользователя

## Вспомогательные классы
* BrowserFactory - в классе описан фабричный метод для создания драйверов под разные браузеры
* CommonTest - общий настроечный класс для выполнения перед и после всех тестов
* ConstructorPage, MainPage, PersonalAccountPage, RegistrationPage, SignInPage - классы тестируемых страниц сервиса
* CommonPage - общий настроечный класс для страниц ConstructorPage, MainPage, PersonalAccountPage, RegistrationPage, SignInPage
* Urls - адреса API и сервиса
* Пакет actions - вспомогательные методы
* Пакет apiMethods - вспомогательные методы для работы с API
* RequestApi - API запросов
* Пакет user - создание объекта пользователя