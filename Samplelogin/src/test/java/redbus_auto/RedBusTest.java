package redbus_auto;

import redbus_auto.BaseTest;
import org.testng.annotations.Test;
import redbus_auto.HomePage;
import redbus_auto.SearchResultsPage;

public class RedBusTest extends BaseTest {

    @Test
    public void automateRedBus() throws InterruptedException {

        HomePage home = new HomePage(driver);
        SearchResultsPage results = new SearchResultsPage(driver);
        BookingPage booking = new BookingPage(driver);

        home.open();
        home.enterFrom("Chennai");
        home.enterTo("Bangalore");
        home.selectDate();
        home.clickSearch();

        results.waitForResults();
        results.clickViewSeats();
        results.selectFirstSeat();

        booking.fillPassengerDetails();
        booking.clickContinue();

        Thread.sleep(3000);  // verify manually
    }
}

