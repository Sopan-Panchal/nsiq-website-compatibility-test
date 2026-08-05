package nsiq.com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestClass {
	
 public WebDriver driver;
//	  public static void main(String[] args) {
	
	public void compaMethod() {
	        String[] browsers = {"chrome", "firefox", "edge"};
	        String url = "https://nsiqinfotech.com/";
	        
	        
	        for (String b : browsers) {
	            WebDriver driver = null;
	            
	           

	            if (b.equalsIgnoreCase("chrome")) {
	               // WebDriverManager.chromedriver().setup();
	                driver = new ChromeDriver();
	                System.out.println("Chrome browser opened successfully");
	               // driver.close();
	            } 
	            else if (b.equalsIgnoreCase("firefox")) {
	               // WebDriverManager.firefoxdriver().setup();
	                driver = new FirefoxDriver();
	               // driver.close();
	                System.out.println("Firefox browser opened successfully");
	            } 
	            else if (b.equalsIgnoreCase("edge")) {
	                //WebDriverManager.edgedriver().setup();
	                driver = new EdgeDriver();
	                //driver.close();
	                System.out.println("Edge browser opened successfully");
	            }

	            if (driver != null) {
	                driver.get(url);
	                System.out.println(b.toUpperCase() + " navigated to " + url);
	                driver.quit(); // Uncomment to close each after opening
	            }
	            
	            
	        }
	            
	            

	
	  }
}
