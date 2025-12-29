package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;

public class BaseClass {
	public static WebDriver driver;
	public Properties p;
	
@BeforeClass(groups = {"sanity","regression"})
@Parameters({"os","browser"})
public void setup(String os, String browser) throws IOException {
//	Load properties
	FileReader file = new FileReader(System.getProperty("user.dir")+"//src//test//resources//config.properties");
	p = new Properties();
	p.load(file);
	
	switch (browser.toLowerCase()) {
	case "chrome":driver = new ChromeDriver();break;
	case "edge":driver = new EdgeDriver();break;
	case "firefox":driver = new FirefoxDriver();break;
	default:System.out.println("Invalid browser");return;
	}
//	driver = new ChromeDriver();
	driver.manage().deleteAllCookies();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
	driver.get(p.getProperty("url"));
}
@AfterClass(groups={"sanity","regression"})
public void exit() {
	driver.quit();
}

public String randomCharacter(int count) {
	@SuppressWarnings("deprecation")
	String rndString = RandomStringUtils.randomAlphabetic(count);
	return rndString;
}
public String randomNumbers(int count) {
	String rndNumber = RandomStringUtils.randomNumeric(count);
	return rndNumber;
}

public String ScreenShot(String name) {
	 String ssformat = new SimpleDateFormat("yyyy.MM.dd.HH.ss").format(new Date());
	 
	 TakesScreenshot takeScreenShot = (TakesScreenshot)driver;
	 File sourcefile = takeScreenShot.getScreenshotAs(OutputType.FILE);
	 String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+name+"_"+ssformat+".png";
	 File targetFile = new File(targetFilePath);
	 
	 sourcefile.renameTo(targetFile);
	 
	 return targetFilePath;  
	 
}
}
