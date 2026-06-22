package BrowserCaseStudies;


import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class FireFoxBrowserTesting {
	@Test(priority=0)
	public void FireFoxBrowserTest1() {

		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		//driver.manage().window().maximize();
		
		driver.manage().window().minimize();
		String Title=driver.getTitle();
		System.out.println(Title);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);

	}
	@Test(priority=1)
	public void FireFoxBrowserTest2() {


		FirefoxDriver driver = new FirefoxDriver();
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
	public void FireFoxBrowserTest3(){
	

		FirefoxDriver driver = new FirefoxDriver();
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
	public void FireFoxBrowserTest4() {
	

		FirefoxDriver driver = new FirefoxDriver();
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
	public void FireFoxBrowserTest5() {
	

		FirefoxDriver driver = new FirefoxDriver();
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
	public void FireFoxBrowserTest6() {
	

		FirefoxDriver driver = new FirefoxDriver();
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
	public void FireFoxBrowserTest7() {
	

		FirefoxDriver driver = new FirefoxDriver();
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
	public void FireFoxBrowserTest8() {
	

		FirefoxDriver driver = new FirefoxDriver();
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
	public void FireFoxBrowserTest9() {

		FirefoxDriver driver = new FirefoxDriver();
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





