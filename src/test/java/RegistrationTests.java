import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;


public class RegistrationTests extends TestBase{

   

    @Test
    void registrationTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("user1447");
        $("[data-testid='confirm-password-input']").setValue("user1447").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Username already taken"));
    }

    @Test
    void missingLoginTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("");
        $("[data-testid='register-password-input']").setValue("user1447");
        $("[data-testid='confirm-password-input']").setValue("user1447").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Login is required (minimum 3 characters)"));
    }

    @Test
    void shortLoginTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("us");
        $("[data-testid='register-password-input']").setValue("user1447");
        $("[data-testid='confirm-password-input']").setValue("user1447").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Login must be at least 3 characters"));
    }

    @Test
    void longLoginTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("UserUserUserUserUserUserUserUserUserUserUserUserUserUserUserUserUserUserUser");
        $("[data-testid='register-password-input']").setValue("user1447");
        $("[data-testid='confirm-password-input']").setValue("user1447").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("username размер должен находиться в диапазоне от 3 до 64"));
    }

    @Test
    void wrongPassMin6CharactersTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("pass1");
        $("[data-testid='confirm-password-input']").setValue("pass1").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Password must be at least 6 characters"));
    }

    @Test
    void wrongPassNotMatchTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("pass12");
        $("[data-testid='confirm-password-input']").setValue("pass13").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Passwords do not match"));
    }

    @Test
    void missingPassTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("");
        $("[data-testid='confirm-password-input']").setValue("").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Password is required (minimum 6 characters)"));
    }

    @Test
    void missingRegisterPassTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("");
        $("[data-testid='confirm-password-input']").setValue("pass123").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Password is required (minimum 6 characters)"));
    }

    @Test
    void missingConfirmPassTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("user1");
        $("[data-testid='register-password-input']").setValue("pass123");
        $("[data-testid='confirm-password-input']").setValue("").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Passwords do not match"));
    }

    @Test
    void missingPassAndLoginTest() {
        open("/register");
        $("[data-testid='register-login-input']").setValue("");
        $("[data-testid='register-password-input']").setValue("");
        $("[data-testid='confirm-password-input']").setValue("pass123").pressEnter();
        $("[data-testid='register-error-message']").shouldHave(text("Login and password are required (minimum 3 and 6 characters)"));
    }

}
