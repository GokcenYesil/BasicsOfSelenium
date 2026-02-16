package tests.K04_WebDriverOlusturmaVeKullanma.D01_WebdriverOlusturma_GetVeNavigateMetodlari;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C03_IlkTestOtomasyonu {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();


        //1. testotomasyonu sayfasina gidelim. https://www.testotomasyonu.com/

        driver.get("https://www.testotomasyonu.com/");

        //2. Sayfa basligini(title) yazdirin
        System.out.println(driver.getTitle());

        //3. Sayfa basliginin “Test Otomasyonu” icerdigini test edin

        String expectedPageTitleContent="Test Otomasyonu";
        String actualPageTitle = driver.getTitle();

        assert actualPageTitle != null;
        if (actualPageTitle.contains(expectedPageTitleContent)){
            System.out.println("Page Title Test PASSED");
        }else System.out.println("Page Title test FAILED");


        //4. Sayfa adresini(url) yazdirin

        System.out.println(driver.getCurrentUrl());

        //5. Sayfa url’inin https://testotomasyonu.com/ oldugunu test edin.

        String expectedUrl ="https://testotomasyonu.com/ ";
        String actualUrl= driver.getCurrentUrl();

        assert actualUrl != null;
        if (actualUrl.equals(expectedUrl)){
            System.out.println("Page Url Test PASSED");
        }else System.out.println("Page Url Test FAILED");


        //6. Sayfa handle degerini yazdirin

        System.out.println(driver.getWindowHandle());


        //7. Sayfa HTML kodlarinda “otomasyon” kelimesi gectigini test edin

        String expectedPageSourceContent ="otomasyon";
        String actualPageSource = driver.getPageSource();

        assert actualPageSource != null;
        if (actualPageSource.contains(expectedPageSourceContent)){
            System.out.println("Page Source Test PASSED");
        }else System.out.println("Page Source Test FAILED");


        //8. Sayfayi kapatin.

        Thread.sleep(3000);
        driver.quit();


    }
}
