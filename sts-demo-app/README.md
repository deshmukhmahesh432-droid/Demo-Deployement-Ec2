# STS Demo Spring Boot Application

A ready-to-import and deployable Spring Boot Maven project for Spring Tool Suite (STS).

## How to Import into STS
1. Extract `sts-demo-app.zip`.
2. Open **Spring Tool Suite (STS)**.
3. Go to **File** > **Import...** > **Maven** > **Existing Maven Projects**.
4. Browse to the extracted `sts-demo-app` folder and click **Finish**.

## How to Build the Executable JAR
1. Right-click `sts-demo-app` in **Package Explorer**.
2. Select **Run As** > **Maven build...**.
3. Enter `clean package` in **Goals** and click **Run**.
4. Refresh the project (`F5`) and find `sts-demo-app-0.0.1-SNAPSHOT.jar` inside the `target/` folder.

## How to Deploy / Run the JAR
```bash
java -jar target/sts-demo-app-0.0.1-SNAPSHOT.jar
```
Test endpoints:
- `http://localhost:8080/`
- `http://localhost:8080/api/status`
