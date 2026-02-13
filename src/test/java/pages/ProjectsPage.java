package pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProjectsPage {
    private String byText;
    final SelenideElement pageTitle = $(byText("Create new project"));
    final SelenideElement pageTitleBtn = $x("//*[text()='Create new project']//..//..");
    final ElementsCollection projects = $$x("//tr//a");


    public void  pageOpen(){
        pageTitle.should(exist).shouldBe(Condition.visible, Duration.ofSeconds(10));
        pageTitle.shouldHave(text("Create new project"));

    }

    public void  checkBtnColor(){
        pageTitleBtn.shouldHave(Condition.cssValue("background-color","rgba(64, 64, 220, 1)"));
    }
    public void  checkProjectExist(){
        projects.findBy(text("Sharelane")).shouldBe(visible, Duration.ofSeconds(2));
        projects.findBy(matchText("SB([1-9][0-9][0-9])"));

        projects.shouldHave(CollectionCondition.sizeGreaterThan(4));

        pageTitleBtn.getWrappedElement().sendKeys("Sharelane");
        pageTitleBtn.parent();
    }
}
