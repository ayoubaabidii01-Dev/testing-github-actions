# java-app

A tiny Java app set up with Gradle and JUnit 5 for testing GitHub Actions CI.

## Commands (with Gradle installed)

Build and run tests:
```bash
gradle build
```

Run the app:
```bash
gradle run
gradle run --args="Alex friday"
```

Run only tests:
```bash
gradle test
```

*(Note: This project uses `gradle-version: '8.12.1'` directly in `.github/workflows/gradle.yml` rather than a committed Gradle Wrapper. If you install Gradle locally later, run `gradle wrapper` to add `gradlew`.)*
