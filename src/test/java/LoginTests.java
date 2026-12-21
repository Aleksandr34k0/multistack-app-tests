import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;


public class LoginTests {

    @BeforeAll
    static void setUp() {
        Configuration.holdBrowserOpen = true;
    }

    @Test
    void successfulLoginTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[id='login-input']").setValue("user1");
        $("[id='password-input']").setValue("password1").pressEnter();
        $("[id='welcome-message']").shouldHave(text("Welcome, user1!"));

        closeWebDriver();
    }

    @Test
    void wrongPasswordTest(){
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[id='login-input']").setValue("user1");
        $("[id='password-input']").setValue("password1151").pressEnter();
        $("[id='error-message']").shouldHave(text("Wrong login or password"));

        closeWebDriver();
    }

    @Test
    void wrongLoginTest(){
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[id='login-input']").setValue("user184");
        $("[id='password-input']").setValue("password1").pressEnter();
        $("[id='error-message']").shouldHave(text("Wrong login or password"));

        closeWebDriver();
    }

    @Test
    void missingPasswordTest(){
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/login");
        $("[id='login-input']").setValue("user1");
        $("[id='password-input']").setValue("").pressEnter();
        $("[id='error-message']").shouldHave(text("Password is required (minimum 6 characters)"));

        closeWebDriver();
    }
}

