package tests.K05_WebElementsLocators.D01_WebElementVeLocatorNedir;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C01_SearchTest {
    public static void main(String[] args) throws InterruptedException {



        //Bir test class'ı oluşturun ilgili ayarları yapın
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //https://www.testotomasyonu.com/ adresine gidin
        driver.navigate().to("https://www.testotomasyonu.com/");

        //Urun arama kutusunu locate edin ve kaydedin
        WebElement aramaKutusu= driver.findElement(By.id("global-search"));

        //Arama kutusuna "shoe" yazdırın
        aramaKutusu.sendKeys("shoe");

        //Arama işlemini yapabilmek için enter tuşuna basın
        aramaKutusu.submit();

        Thread.sleep(3000);

        //Sayfayı kapatın

        driver.quit();
    }
}
