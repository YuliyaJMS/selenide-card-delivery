package ru.netology.selenide;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DataGenerator {
    private DataGenerator() {
    }

    public static String generateDate(int shift) {
        return LocalDate.now().plusDays(shift).format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public static String generateCity() {
        return "Москва";
    }

    public static String generateName() {
        return "Иван Иванов";
    }

    public static String generatePhone() {
        return "+79999999999";
    }
}
