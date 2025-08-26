import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginHerokuAppTests extends BaseTest{
    @Test(description = "Login herokuapp")
    public void testLoginCuSuccesXPath(){
        driver.get("https://the-internet.herokuapp.com/login");
        WebElement username = driver.findElement(By.xpath("//*[@id=\"username\"]"));
        WebElement password = driver.findElement(By.xpath("//*[@id=\"password\"]"));
        WebElement buton = driver.findElement(By.xpath("//*[@id=\"login\"]/button/i"));
        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        buton.click();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("/secure"));
        WebElement mesaj = driver.findElement(By.id("flash"));
        Assert.assertTrue(mesaj.isDisplayed());
        Assert.assertTrue(mesaj.getText().contains("You logged into a secure area!"));
    }

    @Test
    public void TestLoginEsuat(){
        driver.get("https://the-internet.herokuapp.com/login");
        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement buton = driver.findElement(By.cssSelector("button"));
        username.sendKeys("tomsmith");
        password.sendKeys("WrongPassword!");
        buton.click();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("/login"));
        WebElement mesajFail = driver.findElement(By.id("flash"));
        Assert.assertTrue(mesajFail.isDisplayed());
        Assert.assertTrue(mesajFail.getText().contains("Your password is invalid!"));
    }
}

