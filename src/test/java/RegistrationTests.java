import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;


public class RegistrationTests {

    @BeforeAll
    static void setUp() {
        Configuration.holdBrowserOpen = true;
    }

    @Test
    void registrationTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("user1447");
        $("[data-testid='confirm-password-input']").setValue("user1447").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Username already taken"));


        closeWebDriver();
    }

    @Test
    void wrongPassMin6CharactersTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("pass1");
        $("[data-testid='confirm-password-input']").setValue("pass1").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Password must be at least 6 characters"));

        closeWebDriver();
    }

    @Test
    void wrongPassNotMatchTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("pass12");
        $("[data-testid='confirm-password-input']").setValue("pass13").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Passwords do not match"));

        closeWebDriver();
    }

    @Test
    void emptiPassTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("");
        $("[data-testid='confirm-password-input']").setValue("").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Password is required (minimum 6 characters)"));

        closeWebDriver();
    }

}
