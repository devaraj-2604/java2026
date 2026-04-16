# Java Login Web Application

This project is a simple Java web application that provides a login functionality. It is structured as a Maven project and packaged as a WAR file for deployment on a servlet container.

## Project Structure

```
java-login-webapp
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           ├── controller
│   │   │           │   └── LoginServlet.java
│   │   │           ├── model
│   │   │           │   └── User.java
│   │   │           └── service
│   │   │               └── AuthService.java
│   │   └── webapp
│   │       ├── WEB-INF
│   │       │   ├── web.xml
│   │       │   └── jsp
│   │       │       ├── login.jsp
│   │       │       └── welcome.jsp
│   │       └── index.jsp
│   └── test
│       └── java
│           └── com
│               └── example
│                   ├── controller
│                   │   └── LoginServletTest.java
│                   └── service
│                       └── AuthServiceTest.java
├── pom.xml
└── README.md
```

## Features

- User authentication with a login form.
- Redirects users based on authentication success or failure.
- Unit tests for both the `LoginServlet` and `AuthService` classes.

## Setup Instructions

1. **Clone the repository**:
   ```
   git clone <repository-url>
   cd java-login-webapp
   ```

2. **Build the project**:
   Ensure you have Maven installed, then run:
   ```
   mvn clean package
   ```

3. **Deploy the WAR file**:
   The generated WAR file can be found in the `target` directory. Deploy it to your preferred servlet container (e.g., Apache Tomcat).

4. **Access the application**:
   Open your web browser and navigate to `http://localhost:8080/java-login-webapp` to access the login page.

## Usage

- Enter your username and password in the login form.
- Upon successful authentication, you will be redirected to a welcome page.
- If authentication fails, an error message will be displayed.

## Testing

Unit tests are included for both the `LoginServlet` and `AuthService` classes. To run the tests, use the following Maven command:
```
mvn test
```

## License

This project is licensed under the MIT License. See the LICENSE file for more details.