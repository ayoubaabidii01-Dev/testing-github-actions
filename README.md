# Dumb Java App

A tiny zero-dependency Java app built for testing CI pipelines (like GitHub Actions).

## Commands

Compile:
```bash
javac -d out src/App.java src/AppTest.java
```

Run the app:
```bash
java -cp out App
java -cp out App Alex friday
```

Run the tests (exits with code `1` if any test fails):
```bash
java -cp out AppTest
```
