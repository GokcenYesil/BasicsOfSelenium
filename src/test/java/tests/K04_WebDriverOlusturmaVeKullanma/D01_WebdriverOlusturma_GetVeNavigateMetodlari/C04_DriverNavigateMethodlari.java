package tests.K04_WebDriverOlusturmaVeKullanma.D01_WebdriverOlusturma_GetVeNavigateMetodlari;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C04_DriverNavigateMethodlari {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // testotomasyonu anasayfaya gidin

        driver.get("https://www.testotomasyonu.com/");

        // wisequarter anasayfaya gidin
        driver.get("https://www.wisequarter.com/");

        Thread.sleep(3000);

        // testotomasyonu anasayfaya geri donun
        driver.navigate().back();
        Thread.sleep(3000);

        // yeniden wisequarter anasayfaya gidin
        driver.navigate().forward();

        Thread.sleep(3000);
        driver.quit();



    }
}
