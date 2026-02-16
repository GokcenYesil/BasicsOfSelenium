package tests.K04_WebDriverOlusturmaVeKullanma.D01_WebdriverOlusturma_GetVeNavigateMetodlari;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C05_NavigateMetodlariTest {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();


        //Youtube ana sayfasına gidin
        driver.get("https://www.youtube.com/");

        //url'nin "youtube" içerdiğini test edin
        String expectUrlContent="youtube";
        String actualUrl=driver.getCurrentUrl();

        if (actualUrl.contains(expectUrlContent)){
            System.out.println("Content Control Test PASSED");
        }else System.out.println("Content Control Test FAILED");

        //Testotamasyonu sayfasına gidin.https://www.testotomasyonu.com/
        driver.navigate().to("https://www.testotomasyonu.com/");

        //Title'ın test otomasyonu içerdiğini test edin
        String expTitleContent="test otomasyonu";
        String actualTitle = driver.getTitle();

        if (actualTitle.contains(expTitleContent)){
            System.out.println("Title Content Test PASSED");
        }else System.out.println("Title Content Test FAILED");

        Thread.sleep(3000);

        //Tekrar YouTube sayfasına dönün
        driver.navigate().back();

        //Title'ın "YouTube" olduğunu test edin
        String expectedTitle ="YouTube";
        actualTitle= driver.getTitle();

        if (actualTitle.equals(expectedTitle)){
            System.out.println("Title Control Test PASSED");
        }else System.out.println("Title Control Test FAILED");

        //Sayfayi yenileyin
        driver.navigate().refresh();

        //Sayfayı kapatın/tüm sayfaları kapatın

        Thread.sleep(3000);
        driver.quit();
    }
}
