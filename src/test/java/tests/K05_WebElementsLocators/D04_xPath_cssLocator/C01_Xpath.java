package tests.K05_WebElementsLocators.D04_xPath_cssLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C01_Xpath {
    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


//1- https://testotomasyonu.com/addremove/ adresine gidin

        driver.navigate().to("https://www.testotomasyonu.com/addremove/");


//2- Add Element butonuna basin

        driver.findElement(By.xpath("//button[@id='sub-btn']")).click();

//3- Remove butonu’nun gorunur oldugunu test edin

        WebElement removeButton= driver.findElement(By.xpath("//*[@*='remove-btn']"));
        if (removeButton.isDisplayed()){
            System.out.println("Remove Button Visibility Test PASSED");
        }else System.out.println("Remove Button Visibility Test FAILED");


//4- Remove tusuna basin
        removeButton.click();

//5- “Add/Remove Elements” yazisinin gorunur oldugunu test edin

        //WebElement addRemoveButton = driver.findElement(By.tagName("h2"));

            WebElement addRemoveButton = driver.findElement(By.xpath("//h2"));

            if (addRemoveButton.isDisplayed()){
                System.out.println("Add/Remove Button Visibility Test PASSED");

            }else System.out.println("Add/Remove Button Visibility Test FAILED");

//6- sayfayi kapatin

        driver.quit();

    }

}
