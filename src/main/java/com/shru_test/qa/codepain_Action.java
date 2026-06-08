package com.shru_test.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class codepain_Action {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--incognito");

        WebDriver wd = new ChromeDriver(chromeOptions);
        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));

        wd.get("https://codepen.io/rolandixor/pen/mdwZReq");
        By cssRegion = By.cssSelector("(div.CodeMirror");
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cssRegion));
        List<WebElement> cssList =  wd.findElements(cssRegion);

        WebElement cssElement = cssList.get(1);
        WebElement cssTextBox = wd.findElement(cssRegion);

        By textArea = By.tagName("textarea");
        WebElement textAreaElement = cssTextBox.findElement(textArea);

        //when we cant fond the element but cant interact with element then we can
        //use Action class that is hover on element & do operations
        //which will not give element not interactable exception



    }
}
