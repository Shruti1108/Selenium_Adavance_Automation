package com.shru_test.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ibmAssignment_ShadowDOM {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--start-maximized");
        chromeOptions.addArguments("--incognito");

        WebDriver wd = new ChromeDriver(chromeOptions);
        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));

        wd.get("https://www.ibm.com/in-en");

        By menuLocator = By.xpath("//c4d-megamenu-top-nav-menu[@menu-label=\'Infrastructure\']");
        WebElement menu = wd.findElement(menuLocator);
        SearchContext menuParent  = menu.getShadowRoot();

        By infraLocator = By.cssSelector("a");
        WebElement infraElement = menuParent.findElement(infraLocator);
        infraElement.click();

        By insideStorageLocator = By.xpath("//c4d-megamenu-tab[@id='tab-1-0' and  @value='Storage']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(insideStorageLocator));
        wd.findElement(insideStorageLocator).click();

    }
}
