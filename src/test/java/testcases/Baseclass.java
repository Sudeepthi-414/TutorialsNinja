package testcases;

import java.time.Duration;
import java.util.logging.LogManager;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


public class Baseclass {
	
	public WebDriver driver;
	
	/* @BeforeClass
	  @Parameters({"os", "browser"})
	  public void openapp(String os,String br)throws InterruptedException 
	  {
	    switch(br.toLowerCase())
	      {
	      case "chrome": driver=new ChromeDriver(); break;
	      case "edge": driver=new EdgeDriver(); break;
	      default: System.out.println("No matching browser..");
	         return;
	      } 
	     driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
	    driver.manage().window().maximize();
	    Thread.sleep(5000);
	    
	  }*/
	 
	 
	 @BeforeClass
	  public void openapp()throws InterruptedException 
	  {
	    driver = new ChromeDriver();
	     driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    Thread.sleep(5000);
	    
	  }


	  @AfterClass
	  void teardown()
	  {
	  driver.quit();  
	  }
	  
	  
	  
	  public String randomeString()
	  {
	    String generatedString=RandomStringUtils.randomAlphabetic(5);
	    return generatedString;
	  }
	  public String randomeNumber()
	  {
	    String generatedString=RandomStringUtils.randomNumeric(10);
	    return generatedString;
	  }
	  public String randomAlphaNumeric()
	  {
	    String str = RandomStringUtils.randomAlphabetic(3);
	    String num = RandomStringUtils.randomNumeric(3);
	    return(str+"@"+num);
	  }
	  

}
