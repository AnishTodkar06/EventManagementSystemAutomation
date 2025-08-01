package hooks;

import Baseclass.LibraryClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks extends LibraryClass {
    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setUp() {
        logger.info("==== Starting Scenario ====");
        initializeBrowser();
        driver.get("https://webapps.tekstac.com/SeleniumApp1/EventManagement/index.html");
        logger.info("Application launched.");
    }

    @After
    public void tearDown() {
        logger.info("==== Ending Scenario ====");
        closeBrowser();
    }
}