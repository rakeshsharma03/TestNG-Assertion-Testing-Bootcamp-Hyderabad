package BrowserCaseStudies;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class EdgeBrowserTesting {
	@Test(priority=0)
	public void  EdgeBrowserTest1() {

		EdgeDriver driver = new EdgeDriver();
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
	public void  EdgeBrowserTest2() {


		EdgeDriver driver = new EdgeDriver();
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
	public void  EdgeBrowserTest3(){
	

		EdgeDriver driver = new EdgeDriver();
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
	public void  EdgeBrowserTest4() {
	

		EdgeDriver driver = new EdgeDriver();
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
	public void  EdgeBrowserTest5() {
	

		EdgeDriver driver = new EdgeDriver();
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
	public void  EdgeBrowserTest6() {
	

		EdgeDriver driver = new EdgeDriver();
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
	public void  EdgeBrowserTest7() {
	

		EdgeDriver driver = new EdgeDriver();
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
	public void  EdgeBrowserTest8() {
	

		EdgeDriver driver = new EdgeDriver();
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
	@Test(priority=8)
	public void  EdgeBrowserTest9() {

		EdgeDriver driver = new EdgeDriver();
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
