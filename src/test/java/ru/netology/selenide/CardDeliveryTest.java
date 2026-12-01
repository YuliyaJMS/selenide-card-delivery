package ru.netology.selenide;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.appear;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.*;

public class CardDeliveryTest {

    @BeforeAll
    static void setUp() {
        Configuration.baseUrl = "http://localhost:9999";
        Configuration.headless = Boolean.parseBoolean(System.getProperty("selenide.headless", "false"));

        ChromeOptions options = new ChromeOptions();
        options.addArguments("profile.password_manager_leak_detection=false");
        options.addArguments("--no-sandbox");              // ← для CI (Linux)
        options.addArguments("--disable-dev-shm-usage");   // ← для CI (Linux)
        Configuration.browserCapabilities = options;
    }

    @Test
    void shouldSuccessfullyBookCardDelivery() {
        open("/");

        // Город
        $(By.cssSelector("[data-test-id='city'] input"))
                .doubleClick()
                .press(Keys.DELETE)
                .setValue(DataGenerator.generateCity());

        // Дата (+4 дня, гарантированно >= 3)
        String validDate = DataGenerator.generateDate(4);
        $(By.cssSelector("[data-test-id='date'] input"))
                .doubleClick()
                .press(Keys.DELETE)
                .setValue(validDate);

        // ФИО
        $(By.cssSelector("[data-test-id='name'] input")).setValue(DataGenerator.generateName());

        // Телефон
        $(By.cssSelector("[data-test-id='phone'] input")).setValue(DataGenerator.generatePhone());

        // Согласие
        $(By.cssSelector("[data-test-id='agreement']")).click();

        // Кнопка — ИСПРАВЛЕНО: "Забронировать", а не "Запланировать"
        $(withText("Забронировать")).click();

        // Проверяем всплывающее окно об успехе (не более 15 секунд)
        $(withText("Успешно!")).should(appear, Duration.ofSeconds(15));
    }
}