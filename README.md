# QN3-AquaSmart-Meter

Prepaid smart-water-metering `SmartMeter` class for Kalangala Infrastructure Services (KIS) — OOP exam, Question Three.

## Structure (Maven layout)
- `src/main/java/SmartMeter.java` — meter with `meterId`, `creditBalance`, `valveOpen`; `loadToken()`, `recordConsumption()`
- `src/test/java/SmartMeterTest.java` — JUnit 5 tests: loading a token re-opens a closed valve; consumption beyond available credit closes the valve
- `pom.xml` — Maven build file (JUnit 5 dependency + Surefire)

## Run
```bash
mvn test
```
Or compile directly:
```bash
javac src/main/java/SmartMeter.java -d out
```
