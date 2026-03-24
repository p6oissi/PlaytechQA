package qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PlaytechPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String HOME = "https://www.playtechpeople.com";
    private static final String JOBS_EE = HOME + "/jobs-our/?activeLocation=Estonia";

    public PlaytechPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Navigate to the site and dismiss the cookie popup if it appears
    public void open() {
        driver.get(HOME);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll"))).click();
        } catch (TimeoutException ignored) {
            // popup didn't appear
        }
    }

    // Collect all team names from the homepage team cards
    public List<String> getTeams() {
        driver.get(HOME);

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".team-card")));

        return driver.findElements(By.cssSelector(".team-card"))
                .stream()
                .map(card -> card.findElement(By.cssSelector("h6 span")).getText().trim())
                .filter(name -> !name.isBlank())
                .toList();
    }

    // Collect research areas from the "Who we are" page
    public List<String> getResearchAreas() {
        driver.get(HOME + "/life-at-playtech/");

        // Research areas are accordion buttons inside the "Sustainable Gaming" section
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector(".accordionValue .accordion-button")
        ));

        return driver.findElements(By.cssSelector(".accordionValue .accordion-button"))
                .stream()
                .map(el -> el.getText().trim())
                .filter(s -> !s.isBlank())
                .toList();
    }

    // Find one available job link in Estonia for the given city ("Tartu" or "Tallinn").
    public String getJobLink(String city) {
        driver.get(JOBS_EE);

        List<String> links;
        try {
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                    By.cssSelector(".job-item[data-location='estonia']")));

            links = driver.findElements(By.cssSelector(".job-item[data-location='estonia']"))
                    .stream()
                    .map(a -> a.getDomProperty("href"))
                    .toList();
        } catch (TimeoutException e) {
            return "No open position found in " + city;
        }

        for (String link : links) {
            driver.get(link);
            try {
                WebElement locationEl = wait.until(
                        ExpectedConditions.presenceOfElementLocated(By.tagName("spl-job-location")));
                String address = locationEl.getDomAttribute("formattedaddress");
                if (address != null && address.contains(city)) {
                    return link;
                }
            } catch (TimeoutException ignored) {
                // page didn't expose a location element, skip
            }
        }

        return "No open position found in " + city;
    }
}
