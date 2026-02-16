package tests.K05_WebElementsLocators.D05_relativeLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

import java.time.Duration;

public class C01_RelativeLocators {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        driver.get("https://testotomasyonu.com/relativeLocators");



        WebElement motorPhone=driver.findElement(By.id("pic8_thumb"));

        WebElement dslrCamera1= driver.findElement(RelativeLocator.with(By.id("pic7_thumb")).toLeftOf(motorPhone));
        dslrCamera1.click();




        WebElement dslrFoundCheck= driver.findElement(By.cssSelector("div[class=' heading-sm mb-4']"));

        String expectedText="DSLR Camera";
        String actualText=dslrFoundCheck.getText();

        if (actualText.equals(expectedText)){
            System.out.println("Product Finding Test PASSED");
        }else System.out.println("Product Finding Test FAILED");


        driver.navigate().to("https://testotomasyonu.com/relativeLocators ");


        WebElement appleHeadphone= driver.findElement(By.id("pic6_thumb"));

        WebElement dslrCamera2= driver.findElement(RelativeLocator.with(By.id("pic7_thumb")).toRightOf(appleHeadphone));
        dslrCamera2.click();
        WebElement dslrFoundCheck2= driver.findElement(By.cssSelector("div[class=' heading-sm mb-4']"));

        expectedText="DSLR Camera";
        actualText= dslrFoundCheck2.getText();
        if (actualText.equals(expectedText)){
            System.out.println("Product Finding Test2 PASSED");
        }else System.out.println("Product Finding Test2 FAILED");


        Thread.sleep(3000);
        driver.quit();


    }
}
