/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.wangfong.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 *
 * @author qp
 */
public class Selenium2Go {

    public static void main(String[] args) throws InterruptedException {
        searchGoogle();
    }

    public static void searchGoogleV2(){
        WebDriver myBrowser;
        
        String driverPath = "chromedriver.exe";
        
        System.setProperty("webdriver.chrome.driver", driverPath);
        
        ChromeOptions opt = new ChromeOptions();
        opt.addArguments("--incognito");
        opt.addArguments("--lang=zh-cn");  //=vi tiếng việt, en-GB: anh, =zh-cn: tiếng hoa
        
        myBrowser = new ChromeDriver(opt);
        
        myBrowser.get("https://google.com");
        
        myBrowser.manage().window().maximize();
    }
    
    
    public static void searchGoogle() throws InterruptedException {
        //1. khai báo biến đại diện /trỏ đến trình duyệt sẽ đc mở/ được new 
        WebDriver myBrowser;    //biến object thuộc bộ thư viện selenium 
        //thằng này sẽ trỏ đến trình duyệt khi được new 
        //mỗi lần new là 1 trình duyệt được mở ra 
        //1 object Trình duyệt được new trong HEAP \

        //2. Khai báo người em song sinh, gã sẽ  điều khiển trình duyệt 
        //     nó luôn được phát hành song song với phiên bản trình duyệt mà bá tánh sài 
        //      tương thích version với trình duyệt đang xài !!! BẮT BUỘC
        //      Webdriver là tên gọi của người ae song sinh, là file .exe/.dll 
        String driverPath = "chromedriver.exe";

        //3. new Trình Duyệt (mở trình duyệt) gắn kết với người em song sinh 
        System.setProperty("webdriver.chrome.driver", driverPath);
        //giải thích: báo với máy ảo java rằng , có 1 thằng .exe muốn tham gia vào
        // danh sách class mà JVM quản lí 
        //.EXE , .DLL , xả 1 đống class điều khiển trình duyệt vào JVM lúc runtime 
        //và gọi nhóm class này là webdriver.chrome.driver -> hằng số quy ước sẵn rồi 
        //code Selenium qua class Webdriver , ChromeDriver sẽ xài ở dưới đây
        //biết cách chơi với các class .exe vừa rồi , vì chúng đang cùng ở trong máy ảo 
        myBrowser = new ChromeDriver();

        //4. viết code dùng Selenium nói chuyện với người song sinh - driver
        //  driver biết cách nói chuyện với trình duyệt thật đã new !!!
        //  trình duyệt sẵn sàng thông qua người em đưa hết data (trang web trong ram )
        //  cho mình dưới dạng cây DOM - Document Object Model 
        //  trang HTML trả về trong RAM của trình duyệt được xem là 1 cây các object 
        //  node/tag đc xem là 1 object thuộc nhóm WebElement 
        myBrowser.get("https://google.com");    //duyệt trang trên object trình duyệt vừa new 

        myBrowser.manage().window().maximize();
        
        //ta sẽ đi tìm các các tag , và hành xử trên các thẻ. Các thẻ này là object 
        //nằm trong object bự là myBrowser (là field/đặc tính của object bự)
        WebElement searchBox = myBrowser.findElement(By.name("q"));
        //lấy được ô search dưới dạng object
        searchBox.sendKeys("Gét gô");
        searchBox.submit();
        
        Thread.sleep(3000); //app nghỉ 3 giây rồi chạy tiếp lệnh sau 
        //Thread : đa luồng, yêu cầu CPU nghỉ tiến trình 3 giây 
        myBrowser.quit();
        //tắt trình duyệt , kill leak ram đang mở 
        
    }
}
