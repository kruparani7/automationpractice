package Base;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Properties p;


	@BeforeSuite(groups={"Regression","Sanity"})
	@Parameters({"browser"})
	public void open(String browser) throws IOException {
		FileReader file=new FileReader("./src/test/resource/config.properties");
		p=new Properties();
		p.load(file);

		switch(browser.toLowerCase()) {
		case "chrome" : driver=new ChromeDriver(); break;
		case "edge" : driver=new EdgeDriver();break; 
		case "firefox" : driver=new FirefoxDriver();break;
		default : System.out.println("invalid"); return;
		}

		driver.get(p.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	@AfterSuite
	void close() {
		driver.quit();

	}

}
