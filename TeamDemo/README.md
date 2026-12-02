# TeamDemo - Spring Boot GitHub collaboration practice

A simple Spring Boot REST application for four team members. The starter has only one working endpoint. Each member adds a separate dummy endpoint to the same controller and makes their own Git commit. These are practice endpoints, not real hospital management functionality.

## Requirements

- JDK 17 or later (project targets Java 17)
- Apache Maven 3.6.3 or later, or an IDE with Maven support
- Git and a GitHub account for collaboration
- Internet access for the first Maven dependency download

No database, frontend, or credentials are required.

## Run

Extract the ZIP and open the TeamDemo folder (the folder containing `pom.xml`) as a Maven project in IntelliJ IDEA, Eclipse, Spring Tools, or VS Code with Java support. Run `TeamDemoApplication.java`, or open a terminal in that folder:

```bash
mvn spring-boot:run
```

Open http://localhost:8080/ in a browser. Expected: `Welcome to Team Demo Application`.

Run the included starter test with `mvn test`. Stop the running app with Ctrl+C. If port 8080 is already used, stop the other app or change `server.port` in `src/main/resources/application.properties`.

## Project owner: upload the initial project

Create an empty GitHub repository (do not initialize with a README if following these commands). From the extracted TeamDemo folder:

```bash
git init -b main
git add .
git commit -m "Initial Spring Boot starter project"
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Replace the example URL with your repository URL. Invite teammates under the repository's Settings > Collaborators and have them accept the invitations. The owner can also contribute one of the four endpoints.

## Team members: add your own endpoint

Clone the shared repository once (replace the example URL):

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
cd YOUR-REPOSITORY
git config user.name "Your Name"
git config user.email "Your GitHub-associated email"
```

Each member should sign in using their own GitHub account. Use a verified email associated with that account (or the GitHub-provided no-reply address).

Work one member at a time so that everyone gets the latest version of the shared controller. Before editing, run `git switch main` and `git pull --ff-only origin main`. Open `src/main/java/com/example/teamdemo/controller/TeamController.java`. Replace only your assigned placeholder comment with the corresponding method below. Keep the other members' code and the class's closing brace intact.

### Member 1 - Patient

```java
@GetMapping("/patient")
public String patient() {
    return "Patient Module Working";
}
```

### Member 2 - Doctor

```java
@GetMapping("/doctor")
public String doctor() {
    return "Doctor Module Working";
}
```

### Member 3 - Appointment

```java
@GetMapping("/appointment")
public String appointment() {
    return "Appointment Module Working";
}
```

### Member 4 - Billing

```java
@GetMapping("/billing")
public String billing() {
    return "Billing Module Working";
}
```

Restart the app and test your endpoint in the browser. Then commit and push your own change. Example for Member 1:

```bash
git add src/main/java/com/example/teamdemo/controller/TeamController.java
git commit -m "Add patient demo endpoint"
git push origin main
```

Use a commit message matching your own endpoint. If the main branch is protected, create a feature branch, push that branch and open a pull request instead. If a push is rejected because a teammate pushed first, integrate their changes and resolve conflicts before pushing; do not force-push.

## Expected endpoints after all four members contribute

| URL | Response |
| --- | --- |
| http://localhost:8080/ | Welcome to Team Demo Application |
| http://localhost:8080/patient | Patient Module Working |
| http://localhost:8080/doctor | Doctor Module Working |
| http://localhost:8080/appointment | Appointment Module Working |
| http://localhost:8080/billing | Billing Module Working |

The four module URLs return 404 until the corresponding methods are added. GitHub's commit history should show each member's actual contribution. This is a demo collaboration exercise, not a finished hospital management system.
