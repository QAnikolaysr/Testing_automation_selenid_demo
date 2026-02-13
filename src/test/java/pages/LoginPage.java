package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class LoginPage {
    final SelenideElement userInput = $("[placeholder='Work email']");
    final SelenideElement passwordInput = $x("//*[@type='password']");
    final SelenideElement loginBtn = $x("//*[text()='Sign in']");

    public void openPage(){
        Selenide.open("login");
    }

    public void login() {
        userInput.setValue("tashapas3579@gmail.com");
        passwordInput.setValue("OCmaryland");
        loginBtn.click();
    }
}
