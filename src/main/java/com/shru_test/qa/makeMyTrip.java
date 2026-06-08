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

public class makeMyTrip {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--incognito");

        WebDriver wd = new ChromeDriver(chromeOptions);
        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));

        wd.get("https://www.makemytrip.com/flights/");

        By closePop = By.xpath("//span[@data-cy='closeModal']");
        WebElement closeModalButton = wait.until(ExpectedConditions.elementToBeClickable(closePop));
        closeModalButton.click();

        By chatPop = By.xpath("//img[@alt='minimize']");
        WebElement closeChat = wait.until(ExpectedConditions.visibilityOfElementLocated(chatPop));
        closeChat.click();

        //from city locator
        By fromCityLocator = By.xpath("//label[@for='fromCity']");
        WebElement fromCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityLocator));
        fromCityLabel.click();

        By fromCityInputLocator = By.xpath("//input[@placeholder='From' and @type='text']");
        WebElement fromCityInput = wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityInputLocator));
        fromCityInput.sendKeys("Pune");

        //get list of all cities
        By fromCityInputList = By.xpath("//ul[@role='listbox']//li");
        //wait till all elements get loaded in list
        wait.until(
                ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(fromCityInputList),
                        ExpectedConditions.numberOfElementsToBeLessThan(fromCityInputList, 12)));
        //create list of that webelements
        List<WebElement> fromCityList = wait.until(ExpectedConditions.
                presenceOfAllElementsLocatedBy(fromCityInputList));

        for (WebElement list : fromCityList) {
            System.out.println(list.getText());
        }

        fromCityList.get(0).click();

        //Thread.sleep(2000);
        //to city locator
        By toCityLocator = By.xpath("//label[@for='toCity']");
        WebElement toCityLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityLocator));
        toCityLabel.click();

        By toCityInputLocator = By.xpath("//input[@placeholder='To' and @type='text']");
        WebElement toCityInput = wait.until(ExpectedConditions.visibilityOfElementLocated(toCityInputLocator));
        toCityInput.sendKeys("Mumbai");

        //get list of all cities
        Thread.sleep(2000);
        By toCityInputList = By.xpath(
                "//ul[@role='listbox']//li");
        //wait till all elements get loaded in list
        wait.until(
                ExpectedConditions.and(ExpectedConditions.visibilityOfElementLocated(toCityInputList),
                        ExpectedConditions.numberOfElementsToBeLessThan(toCityInputList, 12)));

        //create list of that webelements
        List<WebElement> toCityList = wait.until(ExpectedConditions.
                visibilityOfAllElementsLocatedBy(toCityInputList));

        for (WebElement list : toCityList) {
            System.out.println(list.getText());
        }

        fromCityList.get(0).click();

        //select date 5 days from today's date so select all month
    }

}
