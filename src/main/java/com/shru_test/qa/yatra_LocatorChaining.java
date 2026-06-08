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

public class yatra_LocatorChaining {
    public static void main(String[] args) throws InterruptedException{


        ChromeOptions options = new ChromeOptions();
        //options.addArguments("--start-maximize");
        options.addArguments("--disable-notifications");
        options.setExperimentalOption("useAutomationExtension", false);


        WebDriver driver = new ChromeDriver(options);
        driver.get("https://yatra.com");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        By close = By.xpath("//img[@alt='cross']");
        driver.findElement(close).click();

        By calendar = By.xpath("//div[@aria-label=\"Departure Date inputbox\"]");
        wait.until(ExpectedConditions.elementToBeClickable(calendar));
        driver.findElement(calendar).click();
        /// ////////////////////////////////////////////////////////////////////////////////////////
        //select whole calndar having 2 months elements
        By currenttMonth = By.xpath("//div[@class=\"react-datepicker__month\"]");
        List<WebElement> month = driver.findElements(currenttMonth);

        //for current month
        WebElement currentMonth = month.get(0);

        Thread.sleep(2000);

        By firstMonthdates = By.xpath(".//div[contains(@class,'react-datepicker__day')]"); // this will give only that class search
        List<WebElement> days = currentMonth.findElements(firstMonthdates); // instead of whole DOM we will ask to search only in 1st month calendar
        //so we use here currentmonth instead of driver

        //to get date & price
        /*for(WebElement day : days)
        {
            System.out.println(day.getText());
        }*/
        //get only price
        By priceOfDay = By.xpath(".//span[@class='custom-day-content ']");
        List<WebElement> price = currentMonth.findElements(priceOfDay);
        /*for(WebElement prices : price)
        {
            System.out.println(prices.getText());
        }*/

        //to get lowest price
        int lp = Integer.MAX_VALUE;
        WebElement dayOfPrice = null;
        for(WebElement prices : price)
        {
            String priceText = prices.getText();
            priceText = priceText.replace("₹","").replace(",","");

            if(Integer.parseInt(priceText) < lp)
            {
                lp = Integer.parseInt(priceText);
                dayOfPrice = prices;
            }

        }
        System.out.println("Lowest price of current month is " + " " + lp);
        WebElement dateOfLowestPrice = dayOfPrice.findElement(By.xpath(".//../.."));
        System.out.println(dateOfLowestPrice.getAttribute("aria-label"));

/// ////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        WebElement nextMonth = month.get(1);
        By nextMonthdates = By.xpath(".//div[contains(@class,'react-datepicker__day')]"); // this will give only that class search
        List<WebElement> dayss = nextMonth.findElements(nextMonthdates); // instead of whole DOM we will ask to search only in 1st month calendar
        //so we use here currentmonth instead of driver

        /*for(WebElement day : dayss)
        {
            System.out.println(day.getText());
        }*/

        By priceOfNextMonth = By.xpath(".//span[@class='custom-day-content ']");
        List<WebElement> priceNM = nextMonth.findElements(priceOfNextMonth);
        //to get lowest price
        int lp1 = Integer.MAX_VALUE;
        WebElement dayOfPrice1 = null;
        for(WebElement prices : priceNM)
        {
            String priceText = prices.getText();
            if(priceText.length() > 0) {
                priceText = priceText.replace("₹", "").replace(",", "");
                int priceintt = Integer.parseInt(priceText);
                if (priceintt < lp1) {
                    lp1 = priceintt;
                    dayOfPrice1 = prices;
                }
            }
        }
        System.out.println("Lowest price of next month is " + " " + lp1);
        WebElement dateOfLowestPrice1 = dayOfPrice1.findElement(By.xpath(".//../.."));
        System.out.println(dateOfLowestPrice1.getAttribute("aria-label"));




        //driver.quit();

    }
}
