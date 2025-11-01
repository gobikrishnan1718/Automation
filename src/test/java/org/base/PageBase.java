package org.base;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class PageBase {

	public static WebDriver driver;
	Properties pro = new Properties();

	public void lauchBrowser(String browserType) {
		try {
			if (browserType.equals("edge")) {
				driver = new EdgeDriver();
				driver.manage().window().maximize();
			}
			if (browserType.equals("chrome")) {
				driver = new ChromeDriver();
				driver.manage().window().maximize();
			}
			if (browserType.equals("firefox")) {
				driver = new FirefoxDriver();
				driver.manage().window().maximize();
			}
		} catch (Exception e) {
//			Assert.assertTrue(false, "Found error in function : " + e.getMessage());
		}
	}

	public String getPropertyValue(String key) {
		String propertyValue = null;
		try {
			FileInputStream file = new FileInputStream("./data.properties");
			pro.load(file);
			propertyValue = pro.getProperty(key);

		} catch (Exception e) {
		}
		return propertyValue;
	}

}
