package com.shru_test.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class fast_dynamicValuesRetrevial {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--incognito");

        WebDriver wd = new ChromeDriver(chromeOptions);
        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));

        wd.get("https://fast.com/");

        By counterLocator = By.id("speed-value");

        String finalClas;
        while (true) {
            WebElement counter = wait.until(ExpectedConditions.visibilityOfElementLocated(counterLocator));
            finalClas = counter.getAttribute("class");
            if (finalClas != null && finalClas.contains("succeede")) {
                break;
            }

        }
        WebElement counter = wait.until(ExpectedConditions.visibilityOfElementLocated(counterLocator));
        System.out.println(counter.getText());

    }
}
