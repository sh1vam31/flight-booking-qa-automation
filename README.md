# Flight Booking QA Automation

A Selenium WebDriver and TestNG project that automates a round-trip flight search on MakeMyTrip. The test opens Chrome, dismisses the popup if it appears, selects Pune and Hyderabad, chooses travel dates, and submits the search.

## Run locally

Install JDK 21, Maven, and Google Chrome. From the project root, run the test with an internet connection.

```bash
mvn -Dtest=TestCases test
```

Before running, update the hard-coded return date in [`HomePage.java`](src/test/java/com/BokkFlight/pom/HomePage.java) to a selectable date after the departure date. The current value, November 4, 2026, has passed.

[`TestCases.java`](src/test/java/com/BookFlight/testCases/TestCases.java) defines the test flow. `HomePage.java` holds the page locators and browser actions.
