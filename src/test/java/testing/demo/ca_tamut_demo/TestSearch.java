package testing.demo.ca_tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestSearch {
	WebDriver driver;
	@BeforeClass
	public void setupClass() {
		System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
	}
	@BeforeMethod
	public void setup() {
	    ChromeOptions options = new ChromeOptions();
	    options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");
	    
		driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.get("https://tamut.edu");
	}
	@Test
	public void testVisitSearch() {
		
		driver.findElement(By.xpath("//div[contains(@class,'think-dream-do')]//a[contains(@href,'visit/index.html')]")).click();
		
		assertTrue(driver.getCurrentUrl().contains("visit"));
	}
	
	@Test
	public void testCSfromSearch() {
		
		WebElement searchBox = driver.findElement(By.id("searchBox"));
		searchBox.sendKeys("Computer Science" + Keys.ENTER);
		
		WebElement csHyperLink = driver.findElement(By.xpath("//a[contains(@href, 'computer-science')]"));
		assertTrue(csHyperLink.isDisplayed());
		csHyperLink.click();
		
		WebElement visitUs = driver.findElement(By.xpath("//span//a[contains(@href,'visit/index.html')]"));
		visitUs.click();
		assertTrue(driver.getCurrentUrl().contains("visit"));
	}
	@Test
	public void testCSbyLinks() {
		driver.findElement(By.linkText("Academics")).click();
		WebElement csHyperLink = driver.findElement(By.xpath("//a[contains(@href, 'computer-science')]"));
		csHyperLink.click();
		assertTrue(driver.getCurrentUrl().contains("academic-programs/computer-science"));
		
		WebElement visitUs = driver.findElement(By.xpath("//span//a[contains(@href,'visit/index.html')]"));
		visitUs.click();
		assertTrue(driver.getCurrentUrl().contains("visit"));
	}
	
	@Test
	public void testWomanSearch() {
		WebElement searchBox = driver.findElement(By.id("searchBox"));
		searchBox.sendKeys("Women" + Keys.ENTER);
		
		WebElement women = driver.findElement(By.xpath("//a[contains(@href, 'https://tamut.edu/alumni/wam/index.html')]"));
		assertTrue(women.isDisplayed());
		women.click();
		
	}
	
	@Test
	public void testWomanLinks() {
		driver.findElement(By.linkText("Alumni & Friends")).click();
		
		assertTrue(driver.getCurrentUrl().contains("alumni"));
		driver.findElement(By.linkText("Women for A&M-Texarkana")).click();
		assertTrue(driver.getCurrentUrl().contains("alumni/wam"));
	}
	
	
	@AfterMethod
	public void tearDown() {
		driver.close();
		driver.quit();
	}
	
	@AfterClass
	public void endMessage() {
		System.out.println("All tests complete");
		
	}
}
