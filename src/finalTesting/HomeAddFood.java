package finalTesting;

import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
//import org.apache.commons.io.FileUtils;
import java.io.File;
import java.time.Duration;

public class HomeAddFood {
  private WebDriver driver;
  private String baseUrl;
  private boolean acceptNextAlert = true;
  private StringBuffer verificationErrors = new StringBuffer();
  JavascriptExecutor js;
  @Before
  public void setUp() throws Exception {
    System.setProperty("webdriver.chrome.driver", "lib/mac/chromedriver");
    driver = new ChromeDriver();
    baseUrl = "https://www.google.com/";
    //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    js = (JavascriptExecutor) driver;
  }

  @Test
  public void testAddFood() throws Exception {
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
    driver.findElement(By.linkText("Add Food")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/AddFood.html");
    driver.findElement(By.id("restaurantId")).click();
    driver.findElement(By.id("restaurantId")).clear();
    driver.findElement(By.id("restaurantId")).sendKeys("25");
    driver.findElement(By.id("foodName")).click();
    driver.findElement(By.id("foodName")).clear();
    driver.findElement(By.id("foodName")).sendKeys("test");
    driver.findElement(By.id("discount")).click();
    driver.findElement(By.id("discount")).clear();
    driver.findElement(By.id("discount")).sendKeys("test");
    driver.findElement(By.id("pickupTime")).click();
    driver.findElement(By.id("pickupTime")).clear();
    driver.findElement(By.id("pickupTime")).sendKeys("test");
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    driver.findElement(By.linkText("Home")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
  }
  
  @Test
  public void testHomeJoinAlreadyAMemberSignUpHere() throws Exception {
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
    driver.findElement(By.linkText("About")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/Join.html");
    driver.findElement(By.xpath("//a[contains(text(),'Already a member? Log in\n				here')]")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/Login.html");
    driver.findElement(By.linkText("Sign Up Here")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/Signup.html");
    driver.findElement(By.name("userName")).click();
    driver.findElement(By.name("userName")).clear();
    driver.findElement(By.name("userName")).sendKeys("Test");
    driver.findElement(By.name("password")).clear();
    driver.findElement(By.name("password")).sendKeys("123");
    driver.findElement(By.name("addressState")).clear();
    driver.findElement(By.name("addressState")).sendKeys("TX");
    driver.findElement(By.name("addressStreet")).clear();
    driver.findElement(By.name("addressStreet")).sendKeys("xx 123");
    driver.findElement(By.name("addressZIP")).clear();
    driver.findElement(By.name("addressZIP")).sendKeys("12345");
    driver.findElement(By.name("email")).click();
    driver.findElement(By.name("email")).clear();
    driver.findElement(By.name("email")).sendKeys("test@gmail.com");
    driver.findElement(By.name("phone")).click();
    driver.findElement(By.name("phone")).clear();
    driver.findElement(By.name("phone")).sendKeys("123-123-1234");
    driver.findElement(By.name("imageSource")).click();
    driver.findElement(By.name("imageSource")).clear();
    driver.findElement(By.name("imageSource")).sendKeys("https://picsum.photos/200/300");
    driver.findElement(By.xpath("//button[@type='submit']")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/Restaurant");
    
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
  }
  
  @Test
  public void testHomepageSearchbarEyePopSearch() throws Exception {
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
    driver.findElement(By.id("search")).click();
    driver.findElement(By.id("search")).clear();
    driver.findElement(By.id("search")).sendKeys("Reggies");
    driver.findElement(By.xpath("//button[@onclick='search()']")).click();
  }
  
  @Test
  public void testHomeAddFoodAvailableFoodBackToHomepageBottomOfScreenJoin() throws Exception {
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
    driver.findElement(By.linkText("Add Food")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/AddFood.html");
    driver.findElement(By.linkText("Home")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
    driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Join our food provider network'])[1]/following::button[1]")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/Signup.html");
  }
  
  @Test
  public void testHomeABoutHome() throws Exception {
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
    driver.findElement(By.linkText("About")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/Join.html");
    driver.findElement(By.linkText("Home")).click();
    driver.get("http://ec2-3-141-40-94.us-east-2.compute.amazonaws.com:8080/finalProject/MainApp.html");
  }
  
  @After
  public void tearDown() throws Exception {
    driver.quit();
    String verificationErrorString = verificationErrors.toString();
    if (!"".equals(verificationErrorString)) {
      fail(verificationErrorString);
    }
  }

  private boolean isElementPresent(By by) {
    try {
      driver.findElement(by);
      return true;
    } catch (NoSuchElementException e) {
      return false;
    }
  }

  private boolean isAlertPresent() {
    try {
      driver.switchTo().alert();
      return true;
    } catch (NoAlertPresentException e) {
      return false;
    }
  }

  private String closeAlertAndGetItsText() {
    try {
      Alert alert = driver.switchTo().alert();
      String alertText = alert.getText();
      if (acceptNextAlert) {
        alert.accept();
      } else {
        alert.dismiss();
      }
      return alertText;
    } finally {
      acceptNextAlert = true;
    }
  }
}
