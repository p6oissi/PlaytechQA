# playtechqa

Selenium + JUnit 5 tests for [playtechpeople.com](https://www.playtechpeople.com).

## Requirements

- Java 21
- Chrome browser
- IntelliJ IDEA (or any Maven-capable IDE)

## Run

Open in IntelliJ, let Maven sync, then right-click `PlaytechPeopleTest` > Run.
Or from the terminal: `mvn test`

## What it does

1. Lists all teams from the homepage
2. Lists the research areas from the Sustainable Gambling section under Life at Playtech
3. Finds an open position in both Tartu and Tallinn, Estonia, and prints the job links

Results are saved to `output/results.txt`. An example output is at `output/sample_results.txt`.
