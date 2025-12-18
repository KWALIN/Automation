package Base;

//import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import Base.WebDriverManager;

public class TestBase {

    public static WebDriver driver;
    public static Properties prop;

    public TestBase()
    {
           try {
                prop = new Properties();
                FileInputStream fip = new FileInputStream("C:/Users/linfr/OneDrive/Documents/KojoLearning/SeleniumTraining/src/main/java/Config/Config.properties");
                prop.load(fip);
                }catch(FileNotFoundException e){
                e.printStackTrace();
                }catch(IOException e){
                e.printStackTrace();
                }
        }

    public static void initialize()
    {

        String browserName = prop.getProperty("browser");
        driver = WebDriverManager.getInstance(browserName).getDriver();

//        if(browserName.equalsIgnoreCase("chrome"))
//        {
//            WebDriverManager.chromedriver().setup();
//            driver = new ChromeDriver();
//        }
//        else if(browserName.equalsIgnoreCase("firefox"))
//        {
//            WebDriverManager.firefoxdriver().setup();
//            driver = new FirefoxDriver();
//        }
//        else if(browserName.equalsIgnoreCase("edge"))
//        {
//            WebDriverManager.edgedriver().setup();

//            driver = new EdgeDriver();
//        }
//        else{
//            throw new IllegalArgumentException("Browser Not Supported:"+browserName);
//
//        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // launch the application
        driver.get(prop.getProperty("url"));
    }

}
