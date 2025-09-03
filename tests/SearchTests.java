import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.text;

public class SearchTests {

    @Test
    void successfulSearchTest() {
        open("https://qpdv.ru/game/01990b0f-5ea5-7272-875b-cc95504d6c15");

        sleep(5000);

        $("[name=command-name]").setValue("Обосранец2");
        $("[name=capitan-name]").setValue("Главарь2");
        $("[name=email]").setValue("rpalekha@inbox.ru");

        // Выбираем страну "Россия" в выпадашке
        $(".vti__dropdown").click();
        $(".ru").click();

        // Теперь вводим номер
        $(".vti__input").setValue("9876543254");

        $("#game-textarea").setValue("Nctnidsg_rjvvtyn");
        $("[name=personalConsent]").click();
        $(".game-form__bottom__button").click();

        $(".block-complete__header").shouldHave(text("Спасибо, что записались!"));
    }
}


