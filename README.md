# British Time Spoken Converter

A robust Java program that converts digital time (HH:mm) into British English spoken form, following production best practices, modular design, and extensive test coverage.

## Examples
- `00:00` → midnight  
- `12:00` → noon  
- `07:30` → half past seven  
- `09:45` → quarter to ten  
- `06:25` → twenty-five past six  

## Project Structure
```
src/
  main/java/com/example/time/           # Core business logic
    app/Main.java                       # Application entry point
    util/TimeInputParser.java           # Utility for parsing/validating input
    NumberToWordsMapper.java            # Number to words mapping
    TimeToWordsConverter.java           # Time to words conversion
    TimeToWordsConverterFactory.java    # Factory for converter
  test/java/com/example/time/           # Unit tests (JUnit 5)
    NumberToWordsMapperTest.java
    TimeInputParserTest.java
    TimeToWordsConverterTest.java
```

## Requirements
- Java 17+
- Maven
- JUnit 5

## Build & Run

### 1. Clone the repository
```bash
git clone https://github.com/your-username/british-time-spoken.git
cd british-time-spoken
```

### 2. Compile & Run
```bash
mvn clean install
java -cp target/classes com.example.time.app.Main
```

### 3. Run Tests
```bash
mvn test
```

## Design & Best Practices
- **Modular structure**: Clear separation of app, util, and business logic packages
- **Production-grade**: Input validation, error handling, logging, and extensibility
- **OOP principles**: Immutability, stateless utility classes, factory pattern
- **Extensive tests**: Edge cases, invalid input, and boundary values covered
