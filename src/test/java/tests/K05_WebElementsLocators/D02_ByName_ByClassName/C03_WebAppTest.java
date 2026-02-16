package tests.K05_WebElementsLocators.D02_ByName_ByClassName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class C03_WebAppTest {
    public static void main(String[] args) {

        //1- Bir test class’i olusturun ilgili ayarlari yapin

        WebDriver driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //2- http://zero.webappsecurity.com/ adresine gidin

        driver.get("https://zero.webappsecurity.com/");

        //3- “ONLINE BANKING” linkine tiklayin

        driver.findElement(By.id("onlineBankingMenu")).click();

        //4- Resim altinda 6 islem basligi oldugunu test edin
        List<WebElement> TitleElementsList= driver.findElements(By.className("headers"));

        int expectedTitleQuantity =6;
        int actualTitleQuantity= TitleElementsList.size();


        if (actualTitleQuantity==expectedTitleQuantity){

            System.out.println("Title Quantity Test PASSED");
        }else System.out.println("Title Quantity Test FAILED");


        /*
        1.yontem : for loop ile her bir webelementi gozden gecirip
               bir flag ile eger istenen metne esit olan baslik varsa
               sonucu true olarak kaydedebiliriz
        */

        //5- Islem basliklari icinde “Pay Bills” oldugunu test edin

        boolean containPayBills=false;
        
        for (WebElement eachElement  :TitleElementsList ) {

            if (eachElement.getText().equals("Pay Bills")){
                containPayBills=true;
            }
            
        }

        if (containPayBills){
            System.out.println("Pay Bills Test1 PASSED");
        }else  System.out.println("Pay Bills Test1 FAILED");


        /*
       2.yontem : Bos bir String list olusturup
       for loop ile webelement'ler uzerindeki yazilari alip
       String list'e ekleriz,
       Sonra o String listede aranan basligin olup olmadigini test ederiz
        */

        List<String > titleElementTextList=new ArrayList<>();
        
        for (WebElement eachElement  :TitleElementsList ) {

            titleElementTextList.add(eachElement.getText());

        }
        if (titleElementTextList.contains("Pay Bills")){
            System.out.println("Pay Bills Test2 PASSED");
        }else  System.out.println("Pay Bills Test2 FAILED");
        

        //6- Sayfayi kapatin

        driver.quit();

    }

}
