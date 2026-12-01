package factory;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import org.apache.commons.lang3.RandomStringUtils;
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

public class BaseClass {

	public static WebDriver driver;
	public static Logger logger;
	public static Properties prop;
	
	public static WebDriver initializeBrowser() throws IOException {
		prop=getProperties();
		String executionEnv = prop.getProperty("execution_env");
		String browser = prop.getProperty("browser").toLowerCase();
		String os = prop.getProperty("os").toLowerCase();
		if(executionEnv.equalsIgnoreCase("remote")) {
			DesiredCapabilities capability= new DesiredCapabilities();
			//select os
			switch(os) {
			case "windows":
				capability.setPlatform(Platform.WINDOWS);
				break;
			case "mac":
				capability.setPlatform(Platform.MAC);
				break;
			case "linux":
				capability.setPlatform(Platform.LINUX);
				break;
			default:
				System.out.println("No Matching os");
				return null;
			}	
			// Select browser
			switch (browser) {
			case "chrome":
				capability.setBrowserName("chrome");
				break;
			case "edge":
				capability.setBrowserName("MicrosoftEdge");
				break;
			case "firefox":
				capability.setBrowserName("firefox");
				break;
			default:
				System.out.println("No Matching Browser");
				return null;
			}
			driver= new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capability);
		}
		else if (executionEnv.equalsIgnoreCase("local")) {
			switch (browser) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			default:
				System.out.println("Invalid browser name");
				return null;
			}
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return driver;	
	}

	public static WebDriver getDriver() {
		return driver;
	}
	
	public static Properties getProperties()throws IOException {
		FileReader file= new FileReader("./src/test/resources/config.properties");
		prop=new Properties();
		prop.load(file);
		return prop;
	}
	
	public static Logger getLogger() {
		logger=LogManager.getLogger();
		return logger;
	}
	
	public String randomString() {
		String gereratedString= RandomStringUtils.randomAlphabetic(5);
		return gereratedString;
	}
	
	public String randomNumber() {
		String gereratedNumber= RandomStringUtils.randomNumeric(10);
		return gereratedNumber;
	}
	
	public static String randomAlphaNumber() {
	    String generatedString = RandomStringUtils.secure().nextAlphabetic(3);
	    String generatedNumber = RandomStringUtils.secure().nextNumeric(3);
	    return generatedString + generatedNumber;
	}
	
	public String captureScreen(String tname) throws IOException{
		String timeStamp= new SimpleDateFormat("yyyyMMDDhhmmss").format(new Date());
		TakesScreenshot takesScreenshot= (TakesScreenshot) driver;
		File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname +"_" +timeStamp;
		File targetFile= new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}
}
