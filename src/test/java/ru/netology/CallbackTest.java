package ru.netology;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;


import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CallbackTest {
public String generateDate(int days, String pattern){
    return LocalDate.now().plusDays(days).format(DateTimeFormatter.ofPattern(pattern));
}

    @Test
    void SuccessTest() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("Казань");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='name'] input").setValue("Петров Василий");
        $("[data-test-id='phone'] input").setValue("+79221231213");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $(".notification__content").should(Condition.visible, Duration.ofSeconds(15))
                .should(Condition.text("Встреча успешно забронирована на " + planningDate));
}
    @Test
    void NegativeZeroCity() {
        open("http://localhost:9999");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='name'] input").setValue("Петров Василий");
        $("[data-test-id='phone'] input").setValue("+79221231213");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='city'] .input__sub").shouldBe(Condition.visible)
                .shouldHave(Condition.text("Поле обязательно для заполнения"));
    }
    @Test
    void NegativeZeroDate() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("Казань");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE);
        $("[data-test-id='name'] input").setValue("Петров Василий");
        $("[data-test-id='phone'] input").setValue("+79221231213");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='date'] .input__sub").shouldBe(Condition.visible)
                .shouldHave(Condition.text("Неверно введена дата"));
    }
    @Test
    void NegativeZeroName() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("Казань");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='phone'] input").setValue("+79221231213");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='name'] .input__sub").shouldBe(Condition.visible)
                .shouldHave(Condition.text("Поле обязательно для заполнения"));
    }
    @Test
    void NegativeZeroPhone() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("Казань");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='name'] input").setValue("Петров Василий");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='phone'] .input__sub").shouldBe(Condition.visible)
                .shouldHave(Condition.text("Поле обязательно для заполнения"));
    }
    @Test
    void NegativeCheckBox() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("Казань");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='name'] input").setValue("Петров Василий");
        $("[data-test-id='phone'] input").setValue("+79221231213");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='success-notification']").shouldNotBe(Condition.visible);
    }
    @Test
    void NegativeCity() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("L");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='name'] input").setValue("Петров Василий");
        $("[data-test-id='phone'] input").setValue("+79221231213");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='city'] .input__sub").shouldBe(Condition.visible)
                .shouldHave(Condition.text("Доставка в выбранный город недоступна"));
    }
    @Test
    void NegativeDate() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("Казань");
        String planningDate = generateDate(1, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='name'] input").setValue("Петров Василий");
        $("[data-test-id='phone'] input").setValue("+79221231213");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='date'] .input__sub").shouldBe(Condition.visible)
                .shouldHave(Condition.text("Заказ на выбранную дату невозможен"));
    }
    @Test
    void NegativeName() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("Казань");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='name'] input").setValue("Petrov");
        $("[data-test-id='phone'] input").setValue("+79221231213");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='name'] .input__sub").shouldBe(Condition.visible)
                .shouldHave(Condition.text("Имя и Фамилия указаные неверно. Допустимы только русские буквы, пробелы и дефисы."));
    }
    @Test
    void NegativePhone() {
        open("http://localhost:9999");
        $("[data-test-id='city'] input").setValue("Казань");
        String planningDate = generateDate(3, "dd.MM.yyyy");
        $("[data-test-id='date'] input").press(Keys.chord(Keys.SHIFT, Keys.HOME),Keys.DELETE)
                .setValue(planningDate);
        $("[data-test-id='name'] input").setValue("Петров Василий");
        $("[data-test-id='phone'] input").setValue("0");
        $("[data-test-id='agreement']").click();
        $("button.button").click();
        $("[data-test-id='phone'] .input__sub").shouldBe(Condition.visible)
                .shouldHave(Condition.text("Телефон указан неверно. Должно быть 11 цифр, например, +79012345678."));
    }


    }

