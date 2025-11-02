import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Assignment {
    public static void main(String[] args) throws InterruptedException, IOException {
        
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/login");
        Thread.sleep(1000);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        
        //Login
        driver.findElement(By.id("userName")).sendKeys("henna12");
        driver.findElement(By.id("password")).sendKeys("Password@123");
        driver.findElement(By.id("login")).click();
        
        //Validate UserName
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement usernameLabel = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("userName-value"))
        );
        String actualUsername = usernameLabel.getText();
        System.out.println("Logged in user: " + actualUsername);
        Assert.assertEquals(actualUsername, "henna12");
        
        //Click on book store 
        Thread.sleep(2000);
        JavascriptExecutor js1 = (JavascriptExecutor) driver;
        js1.executeScript("window.scrollBy(0,700)");
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait1.until(ExpectedConditions.elementToBeClickable(By.id("gotoStore"))).click();
        
        //search bookstore
        Thread.sleep(1000);
        JavascriptExecutor js2 = (JavascriptExecutor) driver;
        js2.executeScript("window.scrollBy(0,300)");
        Thread.sleep(600);
        
        String searchTitle = "Learning JavaScript Design Patterns";
        driver.findElement(By.id("searchBox")).sendKeys(searchTitle);
        Thread.sleep(1500);
        
        WebElement book = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[text()='" + searchTitle + "']")));
        
        if (book.getText().equalsIgnoreCase(searchTitle)) {
            String author = driver.findElement(By.xpath("//a[text()='" + searchTitle + "']/ancestor::div[@role='row']//div[3]")).getText();
            String publisher = driver.findElement(By.xpath("//a[text()='" + searchTitle + "']/ancestor::div[@role='row']//div[4]")).getText();
            
            System.out.println("Book found: " + searchTitle);
            System.out.println("Author: " + author);
            System.out.println("Publisher: " + publisher);
            
            // Save to CSV file with headers
            try (FileWriter writer = new FileWriter("bookDetails.csv")) {
                // Write CSV headers
                writer.write("Title,Author,Publisher\n");
                
                // Write book data
                writer.write("\"" + searchTitle + "\",\"" + author + "\",\"" + publisher + "\"\n");
                
                System.out.println("Book details saved to bookDetails.csv at the location:" + System.getProperty("user.dir"));
            }
        } else {
            System.out.println("Book not found or title mismatch.");
        }
        
        driver.findElement(By.id("submit")).click();
        
        driver.quit();
    }
}