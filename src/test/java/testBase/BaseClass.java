package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import pageObjects.Base;

public class BaseClass {
	public static WebDriver driver;
	public Properties prop;
	public Logger logger;

	@BeforeClass(groups = { "Sanity", "master", "regression", "datadriven" })
	@Parameters({ "os", "browser" })
	public void setup(String os, String br) throws IOException, URISyntaxException {

		FileInputStream fis = new FileInputStream("./src//test//resources//config.properties");
		prop = new Properties();
		prop.load(fis);
		logger = LogManager.getLogger(this.getClass());

		if (prop.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			if (os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			} else if (os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("No matching os");
				return;
			}

			if (br.equalsIgnoreCase("chrome")) {
				capabilities.setBrowserName("chrome");

			} else if (br.equalsIgnoreCase("edge")) {
				capabilities.setBrowserName("MicrosoftEdge");
			} else if (br.equalsIgnoreCase("firefox")) {
				capabilities.setBrowserName("firefox");
			}

			driver = new RemoteWebDriver(new URI("http://192.168.5.87:4444/wd/hub").toURL(), capabilities);

		}
		if (prop.getProperty("execution_env").equalsIgnoreCase("local")) {
			if (br.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (br.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			} else if (br.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();

			} else {
				return;
			}
		}

		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Base.implicit_Wait));
		driver.get(prop.getProperty("url"));

	}

	public String captureScreenshot(String tname) {
		String timeStamp = new SimpleDateFormat("yyy.MM.dd.mm.ss").format(new Date());

		TakesScreenshot shot = (TakesScreenshot) driver;
		File sourceFile = shot.getScreenshotAs(OutputType.FILE);
		String targetfilepath = System.getProperty("user.dir") + "\\Screenshots\\" + tname + "-" + timeStamp + ".png";
		File targetfile = new File(targetfilepath);
		sourceFile.renameTo(targetfile);
		return targetfilepath;

	}

	@AfterClass(groups = { "Sanity", "master", "regression", "datadriven" })

	public void teardown() {
		driver.quit();
	}
}
