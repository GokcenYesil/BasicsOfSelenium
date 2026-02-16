package tests.K05_WebElementsLocators.D02_ByName_ByClassName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C01_ByClassName {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://www.testotomasyonu.com");

        WebElement searchBox = driver.findElement(By.className("search-input"));

        searchBox.sendKeys("dress");

        searchBox.submit();

        WebElement searchResultElement= driver.findElement(By.className("product-count-text"));

        System.out.println(searchResultElement.getText());

        String searchResultElementStr = searchResultElement.getText();

        searchResultElementStr=searchResultElementStr.replaceAll("\\D","");

        int searchResultQuantity=Integer.parseInt(searchResultElementStr);

            if (searchResultQuantity>0){

                    System.out.println("Search Quantity Test PASSED");

            }else   System.out.println("Search Quantity Test FAILED");



        Thread.sleep(3000);
        driver.quit();

    }
}
