package tests.K05_WebElementsLocators.D02_ByName_ByClassName;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class C02_FindElements {
    public static void main(String[] args) throws InterruptedException {


        //1- Bir test class’i olusturun ilgili ayarlari yapin
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //2- https://www.testotomasyonu.com/ adresine gidin

        driver.navigate().to("https://www.testotomasyonu.com/");

        //3- arama kutusuna phone yazip aratin

        WebElement searchBox= driver.findElement(By.id("global-search"));

        searchBox.sendKeys("phone"+ Keys.ENTER);

        //4- Category bolumunde 8 element oldugunu test edin

        List<WebElement> categoryElementList=
                driver.findElements(By.className("panel-list"));

        int expectedCategoryElementQuantity=8;
        int actualCategoryElementQuantity=categoryElementList.size();

        if (actualCategoryElementQuantity==expectedCategoryElementQuantity){
            System.out.println(" Category Quantity Test PASSED");
        }else System.out.println("Category Quantity Test FAILED");

        //5- Category isimlerini yazdirin

        for (WebElement webElement : categoryElementList) {
            System.out.println(webElement.getText());

        }

        //6- Sayfayi kapatin
        driver.quit();




    }
}
