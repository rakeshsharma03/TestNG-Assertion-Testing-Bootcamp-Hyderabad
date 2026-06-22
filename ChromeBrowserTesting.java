package BrowserCaseStudies;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ChromeBrowserTesting {
	@Test(priority=0)
	public void ChromeBrowserTest1() {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
	    driver.manage().window().maximize();
		
		//driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=1)
	public void ChromeBrowserTest2() {


		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=2)
	public void ChromeBrowserTest3() {
	

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.bing.com/");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=3)
	public void ChromeBrowserTest4() {
	

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.freecrm.com/");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=4)
	public void ChromeBrowserTest5() {
	

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.chase.com/");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=5)
	public void ChromeBrowserTest6() {
	

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://altoro.testfire.net/");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=6)
	public void ChromeBrowserTest7() {
	

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=7)
	public void ChromeBrowserTest8() {
	

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=0)
	public void ChromeBrowserTest9() {

		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}


		
		
		
		
	}


