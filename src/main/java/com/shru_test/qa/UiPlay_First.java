package com.shru_test.qa;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class UiPlay_First {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("http://uiplayground.techwithjatin.com/");

        driver.manage().window().maximize();

        By fname = By.xpath("//input[@data-testid=\"input-first-name\"]");
        driver.findElement(fname).sendKeys("Shruti");

        By lname = By.xpath("//input[@data-testid=\"input-last-name\"]");
        driver.findElement(lname).sendKeys("G");

        By email = By.xpath("//input[@type=\"email\"]");
        driver.findElement(email).sendKeys("wdqw@jhjk.com");

        By password = By.xpath("//input[@type=\"password\"]");
        driver.findElement(password).sendKeys("Test123");

        By phone = By.xpath("//input[@type=\"tel\"]");
        driver.findElement(phone).sendKeys("12345678910");

        By dob = By.xpath("//input[@type=\"date\"]");
        driver.findElement(dob).sendKeys("01");
        driver.findElement(dob).sendKeys("01");
        driver.findElement(dob).sendKeys("2026");

        By female = By.xpath("//input[@value=\"Female\"]");
        driver.findElement(female).click();

        By count = By.xpath("//select[@data-testid=\"input-country\"]");
        WebElement count1 = driver.findElement(count);

        Select country = new Select(count1);
        country.selectByVisibleText("United States");

        By terms = By.xpath("//input[@data-testid=\"input-terms\"]");
        driver.findElement(terms).click();

        By register = By.xpath("//button[@data-testid=\"btn-register\"]");
        driver.findElement(register).click();

        By registrationMessage1 = By.xpath("//div[@data-testid=\"registration-success\"]/div[2]");
        System.out.println(driver.findElement(registrationMessage1).getText());

        By registrationMessage2 = By.xpath("//div[@data-testid=\"registration-success\"]/div[3]");
        System.out.println(driver.findElement(registrationMessage2).getText());









    }

}