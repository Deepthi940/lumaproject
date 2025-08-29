package luma_project;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class Luma_project {
public	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.gecko.driver","C:\\Users\\user\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
         driver=new FirefoxDriver();
         driver.manage().timeouts().pageLoadTimeout(60, TimeUnit.SECONDS);
         driver.manage().window().maximize();
         driver.get("https://magento.softwaretestingboard.com/");
	

            	 
                 
 
      
            
             
        driver.findElement(By.xpath("/html/body/div[2]/header/div[1]/div/ul/li[3]/a")).click();
        String newone=driver.getCurrentUrl();
		System.out.println("Page link: " + newone);
		if(newone.contains("#google_vignette")) {
			 removeadd();
		}

        driver.findElement(By.xpath("/html/body/div[2]/header/div[1]/div/ul/li[3]/a")).click();
        driver.findElement(By.xpath("//*[@id=\"firstname\"]")).sendKeys("Deepthi8");
        driver.findElement(By.xpath("//*[@id=\"lastname\"]")).sendKeys("george");
        driver.findElement(By.xpath("//*[@id=\"email_address\"]")).sendKeys("deepthigeorge0803@gmail.com");
        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Deepthigeorge08@123");
        driver.findElement(By.xpath("//*[@id=\"password-confirmation\"]")).sendKeys("Deepthigeorge08@123");
        driver.findElement(By.xpath("/html/body/div[2]/main/div[3]/div/form/div/div[1]/button")).click();
 

     }
	public static void removeadd() throws InterruptedException
	{
		String link = driver.getCurrentUrl().replace("#google_vignette", "");
		System.out.println("Page link: " + link);
		driver.get(link);
	//	System.out.println("Page link1111111: " + link);

		
	}
 }