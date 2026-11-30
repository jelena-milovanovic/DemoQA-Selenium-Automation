package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

public class BaseTest {

    // Upisujemo static kod deklaracije drivera
    public static WebDriver driver;
    public HomePage homePage;
    public SidebarPage sidebarPage;
    public LoginPage loginPage;
    public ProfilePage profilePage;
    public ExcelReader excelReader;
    public WebTablesPage webTablesPage;
    @BeforeClass
    public void setUp() throws IOException {
        WebDriverManager.chromedriver().setup();
        // Excel file se sada nalazi u korenu projekta i zato mozemo
        // da ga procitamo koristeci ovu komandu
        excelReader = new ExcelReader("TestData.xlsx");
    }

    // Ako imamo neki code ili deo koji se ponavlja kroz razne klase u projektu
    // taj deo mozemo da izdvojimo u posebnu metodu u BaseTest
    // i da je pozivamo gde ima potrebe
    public void logIn() {
        loginPage.inputUsername(excelReader.getStringData("Sheet1", 1,0));
        loginPage.inputPassword(excelReader.getStringData("Sheet1", 1,1));
        loginPage.clickOnLoginButton();
    }

    public void scrollToElement(WebElement element) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        Thread.sleep(1000);
    }



}
