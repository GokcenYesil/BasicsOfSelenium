package tests.K05_WebElementsLocators.D04_xPath_cssLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class C03_Locators {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//2-  https://www.testotomasyonu.com/ adresine gidin
        driver.navigate().to("https://www.testotomasyonu.com/");

//3-  Browseri tam sayfa yapin
        driver.manage().window().maximize();

//4-  Sayfayi “refresh” yapin

        driver.navigate().refresh();

//5-  Sayfa basliginin “Test Otomasyonu” ifadesi icerdigini test edin

        String expectedPageTitleContent="Test Otomasyonu";
        String actualPageTitle=driver.getTitle();

        if (actualPageTitle.contains(expectedPageTitleContent)){

            System.out.println("Page Title Content Test PASSED");
        }else System.out.println("Page Title Content Test FAILED");


//6-  Furniture linkine tiklayin

    driver.findElement(By.xpath("(//a[text()='Furniture'])[3]")).click();



    Actions actions = new Actions(driver);
    actions.sendKeys(Keys.PAGE_DOWN).perform();




//7-  price range filtresinde min degere 40, max degere 200 yazip filtreleyin

        WebElement minBox= driver.findElement(By.cssSelector("input[name='min']"));
        minBox.clear();

        minBox.sendKeys("40");

        WebElement maxBox= driver.findElement(By.cssSelector("input[name='max']"));
        maxBox.clear();

        maxBox.sendKeys("200");

//filtre butonuna basın

        driver.findElement(By.cssSelector("button[onclick='filterPriceRange()']")).click();

//8-  filtreleme sonucunda urun bulunabildigini test edin

        List<WebElement> foundProductsList=driver.findElements(By.xpath("(//img[@class='lazy'])[1]"));

        if (!foundProductsList.isEmpty()){
            System.out.println("Product Finding Test PASSED");
        }else System.out.println("Product Finding Test FAILED");



//9-Ilk urunu tiklayin

        foundProductsList.get(0).click();

//10- Urun fiyatinin 40 ile 200 arasinda oldugunu test edin

        WebElement productPrice=driver.findElement(By.cssSelector("span[id='priceproduct']"));
        String productPriceStr=productPrice.getText();
        productPriceStr=productPriceStr.replaceAll("\\D","");
        Double productpriceDbl=Double.parseDouble(productPriceStr)/100;

        if (productpriceDbl>=40 && productpriceDbl<=200){
            System.out.println("Product Price Range Test PASSED");
        }else System.out.println("Product Price Range Test FAILED");
        System.out.println(productpriceDbl);

//11-Sayfayi kapatin

        Thread.sleep(3000);
        driver.quit();


    }

}
