package com.shru_test.qa;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class UiPlay_DynamicElement {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("http://uiplayground.techwithjatin.com/");

        driver.manage().window().maximize();

        By dynamicElementMenu = By.xpath("//span[text()='Dynamic Elements']/..");
        driver.findElement(dynamicElementMenu).click();

        By addMenuItem = By.xpath("//button[@data-testid='btn-add-item']");
       driver.findElement(addMenuItem).click();

        //add wait as it is on UI

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(addMenuItem));
        driver.findElement(addMenuItem).click();


        wait.until(ExpectedConditions.elementToBeClickable(addMenuItem));
        driver.findElement(addMenuItem).click();

        By items = By.xpath("//div[@class=\"swiggy-card\"]");
        //wait.until(ExpectedConditions.visibilityOfAllElements(items));
        List<WebElement> itemList = driver.findElements(items);

        System.out.println(itemList.size());

        for(WebElement i : itemList)
        {
            System.out.println(i.getText());
        }

        By liveCounter = By.xpath("//div[@data-testid=\"live-counter\"]");
        System.out.println(driver.findElement(liveCounter).getText());

        By hideMenu = By.xpath("//button[@data-testid='btn-toggle-visibility']");
        driver.findElement(hideMenu).click();

        By visiblity = By.xpath("//span[@data-testid='visibility-state']//strong");
        System.out.println(driver.findElement(visiblity).getText());

        String fullText = driver.findElement(By.xpath("//span[@data-testid='visibility-state']")).getText();

        System.out.println(fullText);



        //driver.quit(); //button[@data-testid='btn-toggle-visibility']
    }
}