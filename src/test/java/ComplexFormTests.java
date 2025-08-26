import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ComplexFormTests extends BaseTest{
    @Test
    public void AutomatizareFormular(){
        driver.get("https://apps.qualiadept.eu/yumi-form/");
//        WebElement firstName = driver.findElement(By.xpath("//*[@id=\"firstName\"]"));
//        WebElement lastName = driver.findElement(By.xpath("//*[@id=\"lastName\"]"));
//        WebElement email = driver.findElement(By.xpath("//*[@id=\"userEmail\"]"));
//        WebElement mobile = driver.findElement(By.xpath("//*[@id=\"userNumber\"]"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"firstName\"]"))).sendKeys("Serban");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"lastName\"]"))).sendKeys("Paun");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"userEmail\"]"))).sendKeys("serban_fzr@yahoo.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"userNumber\"]"))).sendKeys("0747117707");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"male\"]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"sports\"]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"currentAddress\"]"))).sendKeys("Amurgului 8A");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"studentForm\"]/div[11]/button"))).click();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));
//        WebElement popup = driver.findElement(By.id("example-modal-sizes-title-lg"));
        assertAllert("Form submitted! Check the console for the data.");
    }

    public void waitAndSendKeys(String by, String Keys){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(by))).sendKeys(Keys);
    }
    public WebElement waitAndGetElement(String by){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(by)));
    }

    public void assertAllert(String alerta){
        Alert alert = driver.switchTo().alert();
        Assert.assertEquals(alert.getText(),alerta);
        alert.dismiss();
    }

    @Test
    public void AutomatizareFormularClean(){
        driver.get("https://apps.qualiadept.eu/yumi-form/");
        WebElement nume = waitAndGetElement("//*[@id=\"firstName\"]");
        nume.sendKeys("Serban");
        waitAndSendKeys("//*[@id=\"lastName\"]", "Paun");
        waitAndSendKeys("//*[@id=\"userEmail\"]", "serban_fzr@yahoo.com");
        waitAndSendKeys("//*[@id=\"userNumber\"]", "0747117707");
        waitAndGetElement("//*[@id=\"male\"]").click();
        waitAndGetElement("//*[@id=\"sports\"]").click();
        WebElement adresa = waitAndGetElement("//*[@id=\"currentAddress\"]");
        adresa.sendKeys("Amurgului 8a");
        waitAndGetElement("//*[@id=\"studentForm\"]/div[11]/button").click();
        assertAllert("Form submitted! Check the console for the data.");
        Assert.assertEquals(adresa.getAttribute("value"), "Amurgului 8a"); //https://stackoverflow.com/questions/32763622/assert-a-text-box-is-empty-in-selenium
        Assert.assertEquals(nume.getAttribute("value"),"Serban");
        // etc.

    }
}
