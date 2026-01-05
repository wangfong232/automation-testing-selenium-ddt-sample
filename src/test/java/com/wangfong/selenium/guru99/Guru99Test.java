/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.wangfong.selenium.guru99;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 *
 * @author qp
 */
public class Guru99Test {
    
    private static WebDriver myBrowser;
    private static final String driverPath = "chromedriver.exe";
    
    @BeforeAll
    public static void setUpClass() {
        //chuẩn bị value cho các biến , khởi động trình duyệt 
        System.setProperty("webdriver.chrome.driver", driverPath);
        
        myBrowser = new ChromeDriver(); //dùng thêm class ChromeOptions để mở ẩn danh, ngôn ngữ,,,

        myBrowser.manage().window().maximize();
    }
    
    //DDT : tách data với test ra
    public static Object[][] initData(){
        return new String[][]{
                              {"mngr651087","AgAdysy"}
                            };
    }
    
    @ParameterizedTest
    @MethodSource(value = "initData")
    public void testLoginGivenRightAccountSaysHelloUserName(String userName, String password) throws InterruptedException {
//        String userName ="mngr651087";
//        String password = "AgAdysy";
        
        
        myBrowser.get("https://demo.guru99.com/V4/");   //duyệt trang trên object trình duyệt 
        
        
        //tìm thẻ username và password qua: CSS selector, JQuery, name,id ,class tuỳ
         //chính là 1 câu query/sql áp dụng cho tìm data thẻ phía sau trình duyệt 
         //xPath , css selector ~~~ SQL
         //trang web            ~~~ CSDL 
         
         //đưa câu query xPath cho myBrowser , tìm thẻ giùm tui giống F12 , ctrl F
         //nếu tìm thấy thẻ, thì đó là 1 object đc trả về , thuộc class WebElement 
         
         WebElement userTag = myBrowser.findElement(By.xpath("(//input[@name='uid'])[1]"));
         userTag.sendKeys(userName);//gõ voà text nếu tìm thấy thẻ/tag
         
         WebElement pwTag = myBrowser.findElement(By.xpath("(//input[@name='password'])[1]"));
         pwTag.sendKeys(password);
         
         WebElement btnLogin = myBrowser.findElement(By.xpath("(//input[@name='btnLogin'])[1]"));
         btnLogin.click();
         Thread.sleep(5000);   //cần chờ chuyển trang xong 
                                        //do mạng , do kĩ thuật FrontEnd nhanh hay chậm 
                                        //khi render ra trang web mới
                                        //ép code mình dừng/wait để đồng bộ
                                        //tốc độ render ra trang mới .tìm ngay tag
                                        //ở trang mới 99% exception 
                                        //do tìm thẻ mới ở trnag cũ, trang mới chưa kịp render
        WebElement helloTag = myBrowser.findElement(By.cssSelector("tr[class='heading3'] td"));
        //lấy được <td> chứa câu xin chào , in thử coi 
       // System.out.println("Hello message after login successfully: "+helloTag.getText());
        
        String actualHelloMsg = helloTag.getText();
        assertEquals("Manger Id : "+userName, actualHelloMsg);
        
         Thread.sleep(5000);
    }
    
    @AfterAll
    public static void tearDownClass() {
        myBrowser.quit();       //donj dep rac , undo khi @Test đã làm thay đổi hiện trạng 
        //nào đó, ví dụ DB có rác do chạy test CRUD 
    }
    
}
