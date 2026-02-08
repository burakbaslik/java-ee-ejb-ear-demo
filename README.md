# Java EE EJB & EAR Demo Project

A comprehensive example of an Enterprise Java application architecture, demonstrating the separation of concerns using (EJB) Enterprise JavaBeans, packaged within an (EAR) Enterprise Application Archive.

This project is designed to show how to structure a multi-module Maven project for deployment on Jakarta EE/Java EE compliant application servers like WildFly or JBoss EAP.

## 📋 Prerequisites

Before you begin, ensure you have the following installed on your machine:

- **JDK 8** or higher (tested with JDK 1.8)
- **Apache Maven** (3.6+)
- **WildFly Application Server** (or JBoss EAP)
- **MySQL Database** (8.0+)
- An IDE like IntelliJ IDEA or Eclipse (optional but recommended)

## 🏗️ Project Structure

The project is organized into a multi-module Maven structure:

- **`enterprise-ear`**: The main packaging module. It bundles the EJB and Client modules into a single `.ear` file for deployment.
- **`ejb-module`**: Contains the business logic, JPA entities, and EJB session beans. This is the server-side core.
- **`client-module`**: A remote client application that connects to the EJB beans deployed on the server.

## 🚀 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/yourusername/java-ee-ejb-ear-demo.git
cd java-ee-ejb-ear-demo
```

### 2. Database Configuration
1.  Create a MySQL database named `users_db` (or update the configuration to match your existing DB).
    ```sql
    CREATE DATABASE users_db;
    ```
2.  Update the database credentials in the project:
    - Open `ejb-module/src/main/resources/hibernate.cfg.xml`.
    - Find the `hibernate.connection.password` property.
    - **Replace `YOUR_PASSWORD_HERE` with your actual MySQL password.**

    ```xml
    <property name="hibernate.connection.password">YOUR_SECURE_PASSWORD</property>
    ```

### 3. Build the Project
Run the following command from the root directory to build all modules:
```bash
mvn clean install
```
This will generate the `enterprise-ear-1.0-SNAPSHOT.ear` file in the `enterprise-ear/target/` directory.

## 📦 Deployment

1.  Make sure your WildFly server is running.
2.  Copy the generated EAR file to the deployment directory:
    ```bash
    cp enterprise-ear/target/enterprise-ear-1.0-SNAPSHOT.ear /path/to/wildfly/standalone/deployments/
    ```
    *(Or manually copy/paste the file if using Windows file explorer)*
3.  Check the server logs to verify that the deployment was successful.

## 🖥️ Usage

Once deployed, the EJBs are available for remote lookup. The `client-module` contains code to invoke these beans.

You can run the client application (depending on how it's implemented) or write your own client code to look up the beans via JNDI.

## 🛠️ Technologies Used

- **Java EE 8 / Jakarta EE**: Core platform.
- **EJB 3.2**: Business logic components.
- **Hibernate / JPA**: Object-Relational Mapping for database access.
- **MySQL**: Relational database.
- **Maven**: Build and dependency management.

## 📝 License

This project is open-source and available under the [MIT License](LICENSE).
