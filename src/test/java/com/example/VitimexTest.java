package com.example;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class VitimexTest {
    WebDriver driver;

    String email = "thanhit0903@gmail.com";
    String password = "Thanhit0903@";

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://vitimex.com.vn/");
    }

    @Test
    public void testRegisterAndLogin() throws InterruptedException {
        // đăng ký
        driver.findElement(By.xpath("/html/body/div[1]/header/div/div/div/div[3]/div/div[3]/a")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div/div/div[1]/h4[2]/a")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div/div/form/div[1]/input")).sendKeys("Nguyen");
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div/div/form/div[2]/input")).sendKeys("Tien Thanh");
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div/div/form/div[3]/div[2]/input")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div/div/form/div[4]/input")).sendKeys("09/03/2007");
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div/div/form/div[5]/input")).sendKeys("nguyenthanh.hn090307@gmail.com");
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div/div/form/div[6]/div/input")).sendKeys("Thanhtien0903@");
        Thread.sleep(1000);
        driver.findElement(By.xpath("/html/body/div[1]/main/div/div/div/div/form/div[8]/div[1]/input")).click();
//        //Resgister
//        driver.findElement(By.cssSelector(".icon-user")).click(); // mở menu tài khoản
//        driver.findElement(By.linkText("Đăng ký")).click();
//
//        driver.findElement(By.id("last_name")).sendKeys("Nguyen");
//        driver.findElement(By.id("first_name")).sendKeys("Van A");
//        driver.findElement(By.id("email")).sendKeys(email);
//        driver.findElement(By.id("password")).sendKeys(password);
//        driver.findElement(By.id("password_confirmation")).sendKeys(password);
//
//        driver.findElement(By.cssSelector("button.btn-register")).click();
//
//        Thread.sleep(2000);
//
//        //Test register success
//        WebElement userName = driver.findElement(By.cssSelector(".account-name"));
//        System.out.println("Đăng ký thành công: " + userName.getText());
//
//        // logout
//        driver.findElement(By.cssSelector(".icon-user")).click();
//        driver.findElement(By.linkText("Đăng xuất")).click();
//
//        // login
//        driver.findElement(By.cssSelector(".icon-user")).click();
//        driver.findElement(By.linkText("Đăng nhập")).click();
//
//        driver.findElement(By.id("customer_email")).sendKeys(email);
//        driver.findElement(By.id("customer_password")).sendKeys(password);
//
//        driver.findElement(By.cssSelector("button.btn-login")).click();
//
//        Thread.sleep(2000);
//
//        // Test login success
//        WebElement userNameLogin = driver.findElement(By.cssSelector(".account-name"));
//        System.out.println("Đăng nhập thành công: " + userNameLogin.getText());
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
