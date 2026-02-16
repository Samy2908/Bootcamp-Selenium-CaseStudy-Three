package com.Webdriver.Casestudy.Three;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class BrowserTestCaseStudy {

	WebDriver driver;

	String ChromeBaseUrl = "https://opensource-demo.orangehrm-live.com/";
	String FirefoxBaseUrl = "http://www.bing.com";
	String EdgeBaseUrl = "http://www.freecrm.com";
	String ChromeBaseUrl2 = "http://www.half.ebay.com";
	String EdgeBaseUrl2 = "https://demo.opencart.com/";

	@Test(priority = 2)
	public void ChromeBroser() {
		driver = new ChromeDriver();
		driver.get(ChromeBaseUrl);
		driver.manage().window().maximize();

		String ExpectedTitle = "Cannot connect";
		String actualTitle = driver.getTitle();
		String Url = driver.getCurrentUrl();

		int UrlLength = Url.length();
		System.out.println("Current Url: " + Url);
		System.out.println("URL Length: " + UrlLength);
		System.out.println("Title : " + actualTitle);

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Title matched: Did a wonderfull job.");
		} else {
			System.out.println("Title not matched.");
		}

		String actualUrl = Url;
		String expectedUrl = driver.getCurrentUrl();
		driver.navigate().refresh();

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched: Did a wonderfull job.");
		} else {
			System.out.println("Url not matched.");
		}

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Congrats, you are on desired Page.");
		}

		System.out.println("==============================");
		driver.quit();
	}

	@Test(priority = 1)
	public void FirefoxBrowser() {
		driver = new FirefoxDriver();
		driver.get(FirefoxBaseUrl);
		driver.manage().window().maximize();

		String ExpectedTitle = "Search - Microsoft Bing";
		String actualTitle = driver.getTitle();
		String Url = driver.getCurrentUrl();
		int UrlLength = Url.length();
		System.out.println("Current Url: " + Url);
		System.out.println("URL Length: " + UrlLength);

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Title matched: Did a wonderfull job.");
		} else {
			System.out.println("Title not matched.");
		}

		String actualUrl = Url;
		String expectedUrl = driver.getCurrentUrl();
		driver.navigate().refresh();

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched: Did a wonderfull job.");
		} else {
			System.out.println("Url not matched.");
		}

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Congrats, you are on desired Page.");
		}

		System.out.println("====================================");
		driver.quit();
	}

	@Test(priority = 0)
	public void EdgeBroser() {
		driver = new EdgeDriver();
		driver.get(EdgeBaseUrl);
		driver.manage().window().maximize();

		String ExpectedTitle = "#1 Free CRM Business Software - Free Forever";
		String actualTitle = driver.getTitle();
		String Url = driver.getCurrentUrl();
		int UrlLength = Url.length();
		System.out.println("Current Url: " + Url);
		System.out.println("URL Length: " + UrlLength);

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Title matched: Did a wonderfull job.");
		} else {
			System.out.println("Title not matched.");
		}

		String actualUrl = Url;
		String expectedUrl = driver.getCurrentUrl();
		driver.navigate().refresh();

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched: Did a wonderfull job.");
		} else {
			System.out.println("Url not matched.");
		}

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Congrats, you are on desired Page.");
		}

		System.out.println("==================================");
		driver.quit();

	}

	@Test(priority = 3)
	public void ChromeBroser1() {
		driver = new ChromeDriver();
		driver.get(ChromeBaseUrl2);
		driver.manage().window().maximize();

		String ExpectedTitle = "Access to this site is blocked";
		String actualTitle = driver.getTitle();
		String Url = driver.getCurrentUrl();

		int UrlLength = Url.length();
		System.out.println("Current Url: " + Url);
		System.out.println("URL Length: " + UrlLength);
		System.out.println("Title : " + actualTitle);

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Title matched: Did a wonderfull job.");
		} else {
			System.out.println("Title not matched.");
		}

		String actualUrl = Url;
		String expectedUrl = driver.getCurrentUrl();
		driver.navigate().refresh();

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched: Did a wonderfull job.");
		} else {
			System.out.println("Url not matched.");
		}

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Congrats, you are on desired Page.");
		}

		System.out.println("==============================");
		driver.quit();
	}

	@Test(priority = 4)
	public void EdgeBrower1() {
		driver = new EdgeDriver();
		driver.get(EdgeBaseUrl2);
		driver.manage().window().maximize();

		String ExpectedTitle = "Your Store";
		String actualTitle = driver.getTitle();
		String Url = driver.getCurrentUrl();
		int UrlLength = Url.length();
		System.out.println("Current Url: " + Url);
		System.out.println("URL Length: " + UrlLength);

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Title matched: Did a wonderfull job.");
		} else {
			System.out.println("Title not matched.");
		}

		String actualUrl = Url;
		String expectedUrl = driver.getCurrentUrl();
		driver.navigate().refresh();

		if (actualUrl.equals(expectedUrl)) {
			System.out.println("Url matched: Did a wonderfull job.");
		} else {
			System.out.println("Url not matched.");
		}

		if (actualTitle.equals(ExpectedTitle)) {
			System.out.println("Congrats, you are on desired Page.");
		}

		System.out.println("====================================");
		driver.quit();

	}

}