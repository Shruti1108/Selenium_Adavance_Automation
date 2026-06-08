package com.shru_test.qa;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class BrokenLinks {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.amazon.com/");
        //Thread.sleep(3000);
        List<WebElement> links = driver.findElements(By.tagName("a"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1000));
        wait.until(ExpectedConditions.visibilityOfAllElements(links));
        System.out.println("link size is " + links.size());

        List<String> urlList = new ArrayList<>();

        for (WebElement link : links) {
            String url = link.getAttribute("href");
            urlList.add(url);
        }
        urlList.parallelStream().forEach(e -> {
            try {
                verifyBrokenLinks(e);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }

    public static void verifyBrokenLinks(String linkUrl) throws IOException {
        URL url = new URL(linkUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setConnectTimeout(5000);
        connection.connect();

        if (connection.getResponseCode() == 200) {
            System.out.println(linkUrl + "Link is not broken");

        } else {
            System.out.println(linkUrl + "Link is broken");
        }


    }
}
