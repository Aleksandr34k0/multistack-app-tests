import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;


public class LoginTests extends TestBase{



    @Test
    void successfulLoginTest() {
        open("/login");
        $("[id='login-input']").setValue("user1");
        $("[id='password-input']").setValue("password1").pressEnter();
        $("[id='welcome-message']").shouldHave(text("Welcome, user1!"));


    }

    @Test
    void wrongPasswordTest(){
        open("/login");
        $("[id='login-input']").setValue("user1");
        $("[id='password-input']").setValue("password1151").pressEnter();
        $("[id='error-message']").shouldHave(text("Wrong login or password"));

        
    }

    @Test
    void wrongLoginTest(){
        open("/login");
        $("[id='login-input']").setValue("user184");
        $("[id='password-input']").setValue("password1").pressEnter();
        $("[id='error-message']").shouldHave(text("Wrong login or password"));

        
    }

    @Test
    void missingPasswordTest(){
        open("/login");
        $("[id='login-input']").setValue("user1");
        $("[id='password-input']").setValue("").pressEnter();
        $("[id='error-message']").shouldHave(text("Password is required (minimum 6 characters)"));

        
    }
}

