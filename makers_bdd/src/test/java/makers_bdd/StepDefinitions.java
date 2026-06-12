package makers_bdd;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StepDefinitions {

    private final WebDriver driver = new FirefoxDriver();

    @Given("I am on the Makers FAQ page")
    public void I_visit_faq_page() {
        driver.get("https://faq.makers.tech/en/knowledge");
    }

    @Given("I am on the Makers homepage")
    public void i_am_on_the_makers_homepage() {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3));

        try {
            driver.get("https://www.makers.tech/");
        } catch (Exception e) {
            System.out.println("Page load took too long, carrying on...");
        }

        System.out.println("Continuing after failed full homepage load attempt...");
    }

    @When("I click the {string} link")
    public void i_click_the_link(String string) {

        String originalWindow = driver.getWindowHandle();
        WebElement bottomLink = driver.findElement(By.linkText(string));
        int originalWindowCount = driver.getWindowHandles().size();


        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bottomLink);
        bottomLink.click();


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        try {
            wait.until(ExpectedConditions.numberOfWindowsToBe(originalWindowCount + 1));
            ;
            Set<String> allWindows = driver.getWindowHandles();

            for (String window : allWindows) {
                if (!window.equals(originalWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }
        } catch (Exception e) {
            System.out.println("No new tab opened, stayed on current tab");
        }
    }

    @Then("I should be on the {string} page")
    public void i_should_be_on_the_page(String string) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        wait.until(ExpectedConditions.titleIs(string));

        assertEquals(string, driver.getTitle());
    }

    @When("I search for {string}")
    public void search_for(String query) throws InterruptedException {
        WebElement mainSearch = driver.findElement(By.id("hs_kb-search-input-module-input"));
        mainSearch.click();
        mainSearch.sendKeys(query);
        mainSearch.submit();
        Thread.sleep(2000); // We should really use a dynamic wait!
    }

    @Then("the results page should display results for this term")
    public void the_results_page_should_display_results_for_this_term() {
        List<WebElement> noResults = driver.findElements(By.className("hs-search__no-results"));
        assertTrue(noResults.isEmpty(), "The 'no results found' message appeared unexpectedly.");
    }

    @Then("there should be {int} results")
    public void there_should_be_results_count_results(int expectedCount) {
        List<WebElement> resultCount = driver.findElements(By.cssSelector("#hsresults li"));
        assertEquals(expectedCount, resultCount.size());

    }

    @Then("the term {string} should appear in the URL")
    public void the_term_should_appear_in_the_url(String string) {
        String Url = driver.getCurrentUrl();
        assertTrue(Url.contains(string), Url);

    }

    @Then("the results body should say no results were found for {string}")
    public void checkNoResultsFoundMessage(String searchString) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchResultHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("hs-search__no-results")));
        assertTrue(searchResultHeader.getText().contains("no results for \"" + searchString + "\""));
    }

    @After
    public void closeBrowser(Scenario scenario){
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "name");
        }
        driver.quit();
    }
}