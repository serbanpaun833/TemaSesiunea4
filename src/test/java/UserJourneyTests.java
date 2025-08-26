import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserJourneyTests extends BaseTest{
    String baseurl = "https://apps.qualiadept.eu/hapiflix";

    String userInputXpath = "/html/body/div/div/form/input[1]";
    String parolaXpath = "/html/body/div/div/form/input[2]";
    String rezultatXpath = "/html/body/div/div[3]/div/div/div/a";
    String submitButton = "/html/body/div/div/form/input[3]";
    String searchButton = "/html/body/div/div[1]/div[2]/a[1]";
    String searchImput = "/html/body/div/div[2]/input";
    String tvShowsButton = "/html/body/div/div[1]/ul/li[2]/a";

    public void login() {
        driver.get(baseurl+"/login.php");
        driver.findElement(By.xpath(userInputXpath)).sendKeys("eztv");
        driver.findElement(By.xpath(parolaXpath)).sendKeys("password");
        driver.findElement(By.xpath(submitButton)).click();
    }

    @Test(groups = {"smoke", "search"})
    public void friendsTest(){
        login();
        driver.findElement(By.xpath(searchButton)).click();
        driver.findElement(By.xpath(searchImput)).sendKeys("Friends");
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(rezultatXpath)));
        Assert.assertTrue(link.isDisplayed());

        WebElement image = link.findElement(By.cssSelector("img"));
        String title = image.getAttribute("title");
        Assert.assertTrue(title.contains("Friends"));
    }

    @Test(groups = {"regression", "navigation"})
    public void tvShowsTest() {
        login();

        // click tv shows
        driver.findElement(By.xpath(tvShowsButton)).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("shows.php"));

        WebElement titlu = driver.findElement(By.cssSelector("h1"));

        Assert.assertEquals(titlu.getText(), "TV Shows");


    }
}
