package BaseLibrary;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class BaseLibrary {

	@Test
	public void lauch()
	{
//		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	}
	public void endOfTask()
	{
		System.out.println("Automation Done");
	}
	
}
