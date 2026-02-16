package tests.K04_WebDriverOlusturmaVeKullanma.D01_WebdriverOlusturma_GetVeNavigateMetodlari;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class C06_WindowMetodlari {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        //https://www.testotomasyonu.com/ sayfasına gidin
        driver.navigate().to("https://www.testotomasyonu.com/");

        //Sayfanın konumunu ve boyutlarını yazdırın
        System.out.println("Açılışta konum: "+driver.manage().window().getPosition());
        System.out.println("Açılışta boyut:"+driver.manage().window().getSize());

        //Sayfayı simge durumuna getirin
        driver.manage().window().minimize();

        //Simge durumunda 3 saniye bekleyip sayfayı maximize yapın
        Thread.sleep(3000);
        driver.manage().window().maximize();

        //Sayfanın konumunu ve boyutlarını maximize durumunda yazdırın
        System.out.println("Maximize durumda sayfa konumu: "+driver.manage().window().getPosition());
        System.out.println("Maximize durumda sayfa boyutu: "+driver.manage().window().getSize());

        Thread.sleep(3000);

        //Sayfayı fullscreen yapın
        driver.manage().window().fullscreen();
        Thread.sleep(3000);


        //Sayfanın konumunu ve boyutlarını fullscreen durumunda yazdırın
        System.out.println("Fullscreen durumda sayfa konumu: "+driver.manage().window().getPosition());
        System.out.println("Fullscreen durumda sayfa boyutu: "+driver.manage().window().getSize());

        //Sayfanın konumun pixel olarak (200,200)'ye getirin
      driver.manage().window().setPosition(new Point(200,200));
        Thread.sleep(3000);

        //Sayfa boyutunu pixel olarak (1000,500) ayarlayın
        driver.manage().window().setSize(new Dimension(1000,500));


        //Sayfayı kapatın
        Thread.sleep(3000);
        driver.quit();
    }
}
