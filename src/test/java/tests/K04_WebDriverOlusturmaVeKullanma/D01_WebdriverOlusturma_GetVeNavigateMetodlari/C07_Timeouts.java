package tests.K04_WebDriverOlusturmaVeKullanma.D01_WebdriverOlusturma_GetVeNavigateMetodlari;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C07_Timeouts {
    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://www.wisequarter.com/");

        String expectedTitleContent="bootcamp";
        String actualTitle= driver.getTitle();
        if (actualTitle.toLowerCase().contains(expectedTitleContent.toLowerCase())){
            System.out.println("Title Content Test PASSED");

            }else System.out.println("Title Content Test FAILED");

        driver.get("https://www.hepsiburada.com/");

        driver.navigate().back();

        driver.quit();



    }
}
