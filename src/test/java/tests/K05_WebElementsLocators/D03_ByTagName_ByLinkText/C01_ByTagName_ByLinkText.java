package tests.K05_WebElementsLocators.D03_ByTagName_ByLinkText;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class C01_ByTagName_ByLinkText {
    public static void main(String[] args) throws InterruptedException {
//1- Bir test class’i olusturun ilgili ayarlari yapin

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


//2- https://www.automationexercise.com/ adresine gidin

        driver.navigate().to("https://www.automationexercise.com/ ");


//3- Sayfada 147 adet link bulundugunu test edin.

        List<WebElement> linkElementList= driver.findElements(By.tagName("a"));

        int expectedLinkQuantity=147;
        int actualLinkQuantity=linkElementList.size();

        if (actualLinkQuantity==expectedLinkQuantity){
            System.out.println("Link Quantity Test PASSED");
        }else  System.out.println("Link Quantity Test FAILED");

//4- Products linkine tiklayin

      driver.findElement(By.partialLinkText("Products")).click();


//5- special offer yazisinin gorundugunu test edin

        WebElement specialOfferText= driver.findElement(By.id("sale_image"));

        if (specialOfferText.isDisplayed()){
            System.out.println("Special Offer Text Visibility Test PASSED");
        }else System.out.println("Special Offer Text Visibility Test FAILED");

//6- Sayfayi kapatin

        Thread.sleep(3000);
        driver.quit();

    }

}
