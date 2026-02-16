package tests.K04_WebDriverOlusturmaVeKullanma.D01_WebdriverOlusturma_GetVeNavigateMetodlari;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C02_DriverGetMetodlari {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("https://testotomasyonu.com");


        System.out.println(driver.getTitle());//Test Otomasyonu - Test Otomasyonu
        System.out.println(driver.getCurrentUrl());//https://testotomasyonu.com/
        System.out.println(driver.getWindowHandle());//A535554FB990C5FDB0CA32015048B86B
        System.out.println(driver.getWindowHandles());//[A535554FB990C5FDB0CA32015048B86B]



        //System.out.println(driver.getPageSource());

        Thread.sleep(3000);
        driver.quit();



    }

}
