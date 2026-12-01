# Дипломный проект: Автоматизация тестирования формы доставки карты

Проект содержит автотесты для проверки формы заказа доставки банковской карты с использованием Selenide, JUnit 5 и Gradle.

## Статус сборки
[![Java CI with Gradle](https://github.com/ВАШ_НИКНЕЙМ/ИМЯ_РЕПОЗИТОРИЯ/actions/workflows/gradle.yml/badge.svg)](https://github.com/ВАШ_НИКНЕЙМ/ИМЯ_РЕПОЗИТОРИЯ/actions/workflows/gradle.yml)

## Технологии
- Java 11
- Selenide 6.19.1
- JUnit Jupiter 5.10.2
- Gradle
- GitHub Actions

## Как запустить тесты локально
1. Убедитесь, что файл `app-card-delivery.jar` находится в папке `artifacts/`.
2. Запустите целевой сервис: `java -jar artifacts/app-card-delivery.jar`
3. В отдельном окне терминала запустите тесты: `./gradlew test`
4. Для запуска в headless-режиме: `./gradlew test -Dselenide.headless=true`