package ru.netology.selenide;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.*;

public class CardDeliveryTest {

    @BeforeAll
    static void setUp() {
        Configuration.baseUrl = "http://localhost:9999";
    }

    @Test
    void shouldSuccessfullyBookCardDelivery() {
        open("/");

        $(By.cssSelector("[data-test-id='city'] input")).setValue(DataGenerator.generateCity());

        String validDate = DataGenerator.generateDate(4);
        $(By.cssSelector("[data-test-id='date'] input"))
                .doubleClick()
                .press(Keys.DELETE)
                .setValue(validDate);

        $(By.cssSelector("[data-test-id='name'] input")).setValue(DataGenerator.generateName());

        $(By.cssSelector("[data-test-id='phone'] input")).setValue(DataGenerator.generatePhone());

        $(By.cssSelector("[data-test-id='agreement']")).click();

        $(withText("Забронировать")).click();

        $(By.cssSelector("div.notification__content"))
                .shouldBe(visible, Duration.ofSeconds(15))
                .shouldHave(text("Встреча успешно забронирована на " + validDate));
    }
}