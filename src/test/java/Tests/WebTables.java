package Tests;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class WebTables extends BaseTest {

    @BeforeMethod
    public void pageSetUp() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demoqa.com/");

        homePage = new HomePage();
        sidebarPage = new SidebarPage();
        webTablesPage = new WebTablesPage();

        homePage.clickOnCard("Elements");
        sidebarPage.clickOnButton("Web Tables");
    }

    @Test(priority = 1)
    public void addOneRecord() throws InterruptedException {
        String firstName = excelReader.getStringData("WebTables", 1, 0);
        String lastName = excelReader.getStringData("WebTables", 1, 1);
        String email = excelReader.getStringData("WebTables", 1, 2);
        String age = String.valueOf(excelReader.getIntegerData("WebTables", 1, 3));
        String salary = String.valueOf(excelReader.getIntegerData("WebTables", 1, 4));
        String department = excelReader.getStringData("WebTables", 1, 5);

        // Kada kreiram novog korisnika, taj korisnik se doda u novi red
        // ispod postojecih korisnika
        // Iz tog razloga bismo koristili .get(3) kada hocemo da dohvatimo taj red
        // jer je novi korisnik u 4. redu
        // U nekoj idealnoj situaciji na testnim okruzenjima bismo brisali
        // sve rekorde pre nego sto dodamo nove
        // Ako bismo testirali na visim okruzenjima onda ne bismo smeli da brisemo
        // rekorde, ali u tom slucaju bismo proverili koliko rekorda
        // postoji pre nego sto mi dodamo novi
        // Zato kreiramo promenljivu koja ce da proveri koliko ima trenutno rekorda
        // Jer danas je to 3, sutra moze biti 10 ili 0

        int numberOfCurrentRecords = webTablesPage.tableRow().size();
        webTablesPage.clickOnAddButton();
        webTablesPage.inputFirstName(firstName);
        webTablesPage.inputLastName(lastName);
        webTablesPage.inputEmail(email);
        webTablesPage.inputAge(age);
        webTablesPage.inputSalary(salary);
        webTablesPage.inputDepartment(department);
        webTablesPage.clickOnSubmitButton();

        // Nemojte mesati funkciju .size() kada hvatamo listu
        // i .get() kada trazimo element u listi
        // .size() nije indeksiran broj - u ovom slucaju postoje 3 rekorda i int = 3
        // A novi rekord koji smo dodali jeste indeksiran i on se moze naci preko .get(3)
        String recordRow = webTablesPage.tableRow().get(numberOfCurrentRecords).getText();
        Assert.assertTrue(recordRow.contains(firstName));
        Assert.assertTrue(recordRow.contains(lastName));
        Assert.assertTrue(recordRow.contains(email));
        Assert.assertTrue(recordRow.contains(age));
        Assert.assertTrue(recordRow.contains(salary));
        Assert.assertTrue(recordRow.contains(department));
    }

    @Test(priority = 2)
    public void addMultipleRecords() throws InterruptedException {
        for (int i = 1; i <= excelReader.getLastRow("WebTables"); i++) {
            String firstName = excelReader.getStringData("WebTables", i, 0);
            String lastName = excelReader.getStringData("WebTables", i, 1);
            String email = excelReader.getStringData("WebTables", i, 2);
            String age = String.valueOf(excelReader.getIntegerData("WebTables", i, 3));
            String salary = String.valueOf(excelReader.getIntegerData("WebTables", i, 4));
            String department = excelReader.getStringData("WebTables", i, 5);

            int numberOfCurrentRecords = webTablesPage.tableRow().size();
            webTablesPage.clickOnAddButton();
            webTablesPage.inputFirstName(firstName);
            webTablesPage.inputLastName(lastName);
            webTablesPage.inputEmail(email);
            webTablesPage.inputAge(age);
            webTablesPage.inputSalary(salary);
            webTablesPage.inputDepartment(department);
            webTablesPage.clickOnSubmitButton();

            String recordRow = webTablesPage.tableRow().get(numberOfCurrentRecords).getText();
            Assert.assertTrue(recordRow.contains(firstName));
            Assert.assertTrue(recordRow.contains(lastName));
            Assert.assertTrue(recordRow.contains(email));
            Assert.assertTrue(recordRow.contains(age));
            Assert.assertTrue(recordRow.contains(salary));
            Assert.assertTrue(recordRow.contains(department));
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

}
