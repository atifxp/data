package testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected WebDriver driver;
    protected Properties p;

    @BeforeSuite
    public void beforeTestSuite(){}

    @BeforeClass
    @Parameters({"os","browser"})
    public void setUp(String os, String browser) throws IOException {
        FileReader file= new FileReader("./src//test//resources/config.properties");
        p= new Properties();
        p.load(file);
//        driver= DriverManager.getDriver();
        switch (browser.toLowerCase()){
            case "chrome": driver= new ChromeDriver(); break;
            case "edge": driver= new EdgeDriver(); break;
            case "firefox": driver= new FirefoxDriver(); break;
            default:
                System.out.println("Invalid Browser name");
                return;
        }
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(p.getProperty("appUrl"));
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown(){
//        DriverManager.quitDriver();
        driver.quit();
    }

    @AfterSuite
    public void afterTestSuite(){

    }
}
