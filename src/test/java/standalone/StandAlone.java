package standalone;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class StandAlone {
    public static WebDriver driver;
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello, StandAlone!");
        // validCredentials();
        // inValidCredentials();
        checkout();
        
    }
    
    public static void validCredentials() throws InterruptedException {
        System.out.println("Validating credentials...");
        // Add logic to validate credentials

        // Setup WebDriver
        System.out.println("Setting up WebDriver...");

        System.setProperty("webdriver.chrome.driver", "/Users/albertsimanjuntak/Downloads/chromedriver-mac-arm64/chromedriver");

        // Disable Chrome password manager and credential service
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        // Optional: run in incognito to avoid saved credentials entirely
        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));



        // Simulate login
        System.out.println("Simulating login...");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.findElement(By.name("login-button")).click();

        Thread.sleep(2000); // Wait for 2 seconds to see the result


        driver.quit();

    }

    public static void inValidCredentials() throws InterruptedException {
        System.out.println("Validating credentials...");
        // Add logic to validate credentials

        // Setup WebDriver
        System.out.println("Setting up WebDriver...");

        System.setProperty("webdriver.chrome.driver", "/Users/albertsimanjuntak/Downloads/chromedriver-mac-arm64/chromedriver");

        // Disable Chrome password manager and credential service
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        // Optional: run in incognito to avoid saved credentials entirely
        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        // Simulate login
        System.out.println("Simulating login...");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce12131");

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.findElement(By.name("login-button")).click();

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.quit();

    }

    public static void checkout() throws InterruptedException {
        System.out.println("Checkout process...");
        // Add logic for checkout
        // This method can be implemented later

        System.setProperty("webdriver.chrome.driver", "/Users/albertsimanjuntak/Downloads/chromedriver-mac-arm64/chromedriver");

        // Disable Chrome password manager and credential service
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        // Optional: run in incognito to avoid saved credentials entirely
        options.addArguments("--incognito");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        // Simulate login
        System.out.println("Simulating login...");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.findElement(By.name("login-button")).click();

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.findElement(By.xpath("//button[@data-test = 'add-to-cart-sauce-labs-backpack']")).click();

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.findElement(By.xpath("//a[@data-test = 'shopping-cart-link']")).click();

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.findElement(By.xpath("//button[@data-test = 'checkout']")).click();

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        // Fill in checkout information
        driver.findElement(By.id("first-name")).sendKeys("Albert");
        driver.findElement(By.id("last-name")).sendKeys("Simanjuntak");
        driver.findElement(By.id("postal-code")).sendKeys("12345");

        driver.findElement(By.xpath("//input[@data-test = 'continue']")).click();

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.findElement(By.xpath("//button[@data-test = 'finish']")).click();

        Thread.sleep(2000); // Wait for 2 seconds to see the result

        driver.quit();

        System.out.println("Checkout completed successfully.");


    }

}
