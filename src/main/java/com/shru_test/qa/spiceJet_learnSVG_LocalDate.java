package com.shru_test.qa;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Arrays;

public class spiceJet_learnSVG_LocalDate {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--incognito");
        chromeOptions.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking"));
        chromeOptions.addArguments("--disable-notifications");


        WebDriver wd = new ChromeDriver(chromeOptions);
        WebDriverWait  wait = new WebDriverWait(wd, Duration.ofSeconds(30));

        wd.get("https://www.spicejet.com/");

        By fromCityLocator = By.xpath("//div[text()='From']//following-sibling::div//input[@type='text']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(fromCityLocator));
        WebElement fromCity = wd.findElement(fromCityLocator);
        fromCity.sendKeys("Mum");

        By toCityLocator = By.xpath("//div[text()='To']//following-sibling::div//input[@type='text']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(toCityLocator));
        WebElement toCity = wd.findElement(toCityLocator);
        toCity.sendKeys("Pun");

        By calendarPickerLocator = By.xpath("//div[@data-testid=\"undefined-calendar-picker\"]");
        WebElement calendarPicker = wait.until(ExpectedConditions.visibilityOfElementLocated(calendarPickerLocator));

        By nextButtonLocator = By.xpath(".//*[local-name()='svg' and @data-testid=\"svg-img\"]");
        WebElement nextButton = calendarPicker.findElement(nextButtonLocator);
        nextButton.click();

        LocalDate date = LocalDate.now();
       //to go to next 2 month
        date = date.plusMonths(2);
        //get the month in string
        String month = date.getMonth().toString(); //date.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        int year = date.getYear();


        // to make the xpath dynamic & to select the forward date from DOM just replace displaying name & year with above variables
        By monthCalendarLocator = By.xpath("//div[@data-testid=\"undefined-month-" + month + "-" + year + "\"]");
        WebElement monthCalendar = wait.until(ExpectedConditions.visibilityOfElementLocated(monthCalendarLocator));

        By dateLocator = By.xpath(".//div[contains(text(),'9')]");
        monthCalendar.findElement(dateLocator).click();





    }



}
