package qa;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import qa.pages.PlaytechPage;
import qa.utils.DriverSetup;
import qa.utils.ResultFile;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PlaytechPeopleTest {

    private WebDriver driver;
    private PlaytechPage page;
    private final StringBuilder output = new StringBuilder();

    @BeforeAll
    void setup() {
        driver = DriverSetup.init();
        page = new PlaytechPage(driver);
        page.open();
    }

    @Test
    @Order(1)
    void teams() {
        List<String> teams = page.getTeams();
        assertFalse(teams.isEmpty(), "No teams found on homepage");

        output.append("Teams (%d total)\n".formatted(teams.size()));
        teams.forEach(t -> output.append("    - ").append(t).append("\n"));
    }

    @Test
    @Order(2)
    void gamblingHarmResearch() {
        List<String> areas = page.getResearchAreas();
        assertFalse(areas.isEmpty(), "No research areas found");

        output.append("\nGambling Harm Research Areas\n");
        areas.forEach(a -> output.append("    - ").append(a).append("\n"));
    }

    @Test
    @Order(3)
    void estoniaJobs() {
        String tartu   = page.getJobLink("Tartu");
        String tallinn = page.getJobLink("Tallinn");

        output.append("\nEstonia Job Links\n");
        output.append("    Tartu:   ").append(tartu).append("\n");
        output.append("    Tallinn: ").append(tallinn).append("\n");

        assertFalse(tartu.startsWith("No"), "No open position found in Tartu");
        assertFalse(tallinn.startsWith("No"), "No open position found in Tallinn");
    }

    @AfterAll
    void teardown() throws IOException {
        System.out.println(output);
        ResultFile.save(output.toString(), "output/results.txt");
        DriverSetup.quit(driver);
    }
}
