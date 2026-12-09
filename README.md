# GameBAIT – Java Web Application

This is a Java Spring Boot web application. Java handles the game state and answer submission; HTML/CSS render the interface; a small JavaScript file runs the browser countdown and hint popup.

## Requirements
- JDK 17 or newer
- Maven 3.6+ (or use the Maven integration in IntelliJ IDEA)

## Run locally
1. Extract the ZIP.
2. Open the `gamebait` folder in IntelliJ IDEA, Eclipse, or VS Code.
3. Make sure the project uses JDK 17.
4. Run `src/main/java/com/gamebait/GameBaitApplication.java`, or run:
   ```bash
   mvn spring-boot:run
   ```
5. Open http://localhost:8080 in your browser.

## Build a runnable JAR
```bash
mvn clean package
java -jar target/gamebait-1.0.0.jar
```

## Deploy online
This project needs a Java-capable host because it runs a Spring Boot server. A static-only hosting setup is not enough. Deploy the project to a Java hosting service such as Render or Railway using the Maven build. Use:
- Build command: `mvn clean package`
- Start command: `java -jar target/gamebait-1.0.0.jar`

The app reads the hosting provider's `PORT` environment variable.

## Game rules implemented
- 10 questions matching the supplied screenshots.
- Every non-empty submitted answer is treated as wrong.
- Fail count increases for each submitted answer.
- Player must submit an answer before proceeding.
- Feedback appears before the NEXT LEVEL button.
- SURRENDER appears after the final answer.
- Hint popup uses the requested message.
- Timeout blurs the screen and provides RESTART and QUIT.
- Quit/restart returns to Question 1.

Note: Each player's game state is stored in their own web session.
