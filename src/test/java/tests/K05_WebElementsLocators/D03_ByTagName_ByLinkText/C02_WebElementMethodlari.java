package tests.K05_WebElementsLocators.D03_ByTagName_ByLinkText;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class C02_WebElementMethodlari {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.navigate().to("https://www.testotomasyonu.com/form ");


        WebElement womanRadio= driver.findElement(By.id("inlineRadio1"));
        WebElement manRadio= driver.findElement(By.id("inlineRadio2"));
        WebElement otherRadio= driver.findElement(By.id("inlineRadio3"));

        womanRadio.click();


        if (womanRadio.isSelected()){
            System.out.println("Gender Choice Test PASSED");
        }else System.out.println("Gender Choice test FAILED");

        if (manRadio.isSelected()){
            System.out.println("Gender Choice test FAILED");
        }else System.out.println("Gender Choice test PASSED");

        if (otherRadio.isSelected()){
            System.out.println("Gender Choice test FAILED");
        }else System.out.println("Gender Choice test PASSED");

        WebElement surnameBox= driver.findElement(By.id("surname"));

        System.out.println("Surname box size: "+ surnameBox.getSize());
        System.out.println("Surname box location: "+ surnameBox.getLocation());


        String expectedSurnameBoxAttribute= "form-control";
        String actualSurnameBoxAttribute = surnameBox.getAttribute("class");
        assert actualSurnameBoxAttribute != null;
        if (actualSurnameBoxAttribute.equals(expectedSurnameBoxAttribute)){
            System.out.println("Class Attribute Value Test PASSED");
        } else  System.out.println("Class Attribute Value Test FAILED");



        Thread.sleep(3000);
        driver.quit();


    }
}
