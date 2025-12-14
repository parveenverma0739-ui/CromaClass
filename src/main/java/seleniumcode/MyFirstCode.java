package seleniumcode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyFirstCode {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
       driver.findElement(By.id("email")).sendKeys("parveen@gmail.com");
       driver.findElement(By.id("pass")).sendKeys("123@123");
      driver.findElement(By.name("login")).click();
	}

}
