package pr;









import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
public class Mini {

	    public static void main(String[] args) {
	        // 1. Launch Browser
	        
	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        // 2. Open URL
	        driver.get("https://opensource-demo.orangehrmlive.com/");

	        // 3. Check if Login button is enabled
	        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
	        if (loginBtn.isEnabled()) {
	            System.out.println("Login button is enabled ✅");
	        } else {
	            System.out.println("Login button is NOT enabled ❌");
	        }

	        // 4. Enter Username & Password
	        driver.findElement(By.name("username")).sendKeys("Admin");
	        driver.findElement(By.name("password")).sendKeys("admin123");

	        // 5. Click Login
	        loginBtn.click();

	        // 6. Verify URL contains "dashboard"
	        String currentURL = driver.getCurrentUrl();
	        if (currentURL.contains("dashboard")) {
	            System.out.println("Successfully landed on Dashboard ✅");
	        } else {
	            System.out.println("Dashboard NOT loaded ❌");
	        }

	        // 7. Go to Admin Tab
	        driver.findElement(By.xpath("//span[text()='Admin']")).click();

	        // 8. Go to Job -> Job Titles
	        driver.findElement(By.xpath("//span[text()='Job ']")).click();
	        WebElement jobTitles = driver.findElement(By.xpath("//a[text()='Job Titles']"));

	        if (jobTitles.isDisplayed()) {
	            System.out.println("Job Titles option is present ✅");
	        } else {
	            System.out.println("Job Titles option NOT found ❌");
	        }

	        jobTitles.click();

	        // 9. Get list of all jobs
	        List<WebElement> jobs = driver.findElements(By.xpath("//div[@class='oxd-table-body']//div[@role='row']"));

	        System.out.println("List of Job Titles:");
	        for (WebElement job : jobs) {
	            System.out.println(job.getText());
	        }

	        // 10. Click Add Button
	        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

	        // 11. Add new Job Title
	        driver.findElement(
	        	    By.xpath("//div[contains(@class,'oxd-input-group')]//input")
	        	).sendKeys("Automation Tester");


	        // 12. Click Save
	        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

	        System.out.println("New Job Added Successfully ✅");

	        // 13. Logout
	        driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
	        driver.findElement(By.xpath("//a[text()='Logout']")).click();

	        System.out.println("Logged out successfully ✅");

	        // 14. Close browser
	        driver.quit();
	    }

	}


/*Launch browser
Login to OrangeHRM
Navigate to Admin → Job → Job Titles
Display all existing job titles
Add a new Job Title
Logout and close browser
*/






