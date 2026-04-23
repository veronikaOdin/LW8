import net.thucydides.core.annotations.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.assertj.core.api.Assertions.assertThat;

public class StepsForSerenity {
    public HomePage homePage;
    public WebDriver driver;
    public ComputerPage computerPage;
    public String siteHomePage = "https://pn.com.ua/";

    @Step("Given the user visits a page")
    public void a_user_visits_a_page(String homePage) {
        this.siteHomePage = homePage;
    }

    @Step("When the user chooses category Computer")
    public void the_user_chooses_category_Computer() {
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\niika\\Desktop\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        homePage = new HomePage(driver);
        driver.get(siteHomePage);
        computerPage = homePage.choiceComputerCategory();
    }

    @Step("Then the user sees subcategory")
    public void the_user_can_see_subcategory_ITService(String subCategory) {
        assertThat(computerPage.getTextITService()).contains(subCategory);
        if (driver != null) {
            driver.quit();
        }
    }
}