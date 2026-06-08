package com.shru_test.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class shadowDom_jatin_AllCss {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--incognito");

        WebDriver wd = new ChromeDriver(chromeOptions);
        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));

        wd.get("https://jatin99.github.io/ShadowDomAssignment/");

        By inputTextLocator = By.cssSelector("input#email");
        wd.findElement(inputTextLocator).sendKeys("jatin");

        By divHeaderTextLocator = By.cssSelector("div.header");
        System.out.println(wd.findElement(divHeaderTextLocator).getText());

        By userNameTextBoxLocator = By.cssSelector("input[name='username']");
        wd.findElement(userNameTextBoxLocator).sendKeys("12345");

        By submitButtonLocator = By.cssSelector("button[type='submit']");
        System.out.println(wd.findElement(submitButtonLocator).getText());

        By combinedClassesText = By.cssSelector("div.main.header");//multiple classes in class tag <class main heder>
        System.out.println(wd.findElement(combinedClassesText).getText());

        By itemOneLocator = By.cssSelector("ul > li");//traverse in css
        System.out.println(wd.findElement(itemOneLocator).getText());

        List<WebElement> itemList = wd.findElements(itemOneLocator);
        System.out.println(itemList.size());

        By thirdItemLocator = By.cssSelector("ul>li:nth-child(3)");//getting nth child
        System.out.println(wd.findElement(thirdItemLocator).getText());

        By nestedSpanLocator = By.cssSelector("div>span");//get span from div
        System.out.println(wd.findElement(nestedSpanLocator).getText());

        By checkBox = By.cssSelector("input:checked");//checkbox is checked
        //System.out.println(wd.findElement(checkBox).getText());

        By loginLink = By.cssSelector("a[href*='login'");//* means contains

        //starts with wildcard for tag <input placeholder="enter name">
        By enterName = By.cssSelector("input^placeholder='name'");//her ^ is starts with

        //ends with wildcard for tag <input placeholder="your email">
        By enterEmail = By.cssSelector("input$placeholder='email'");//her $ is ends with

        /// ///////Shadow DOM
        // 1st find parent of shadow root & then within that find element with CSS selector
        By parentShadow = By.xpath("//my-component");

        //now searchcontext will find shadow element with getShadowRoot method
        WebElement shadowparent= wd.findElement(parentShadow);
        SearchContext shadowContext = shadowparent.getShadowRoot();

        By shadowLocator = By.cssSelector("div.header");
        System.out.println(shadowContext.findElement(thirdItemLocator).getText());

        // method chaining-> here shadow contxt will find the shadow element








    }
}
