# Cricket Scorecard Tracker

A modular Java application to track cricket match scores, batting statistics, and bowling statistics.

## Features
- Tracks runs, balls faced, 4s, 6s for batsmen
- Tracks runs conceded, balls bowled, wickets for bowlers
- Modular services for batting and bowling stats
- Easily extensible for strike rate, economy rate, etc.

## Project Structure
- `model/` → POJOs for players, teams, stats
- `service/` → Business logic
- `controller/` → Match flow orchestration
- `util/` → Helpers like outcome parsing

## How to Run
```bash
mvn clean install
java -jar target/cricket-scorecard-1.0.jar
