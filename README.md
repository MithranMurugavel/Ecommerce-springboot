
### Step 1: Clone the Repository

```bash
git clone https://github.com/MithranMurugavel/Ecommerce-springboot.git
```

Navigate to the project directory:

```bash
cd Ecommerce-springboot
```

### Step 2: Create MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE ecommerce_db;
```

### Step 3: Configure Database Connection

Open:

```text
src/main/resources/application.properties
```

Configure your MySQL credentials:

```properties
spring.application.name=ecommerce-backend

spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db

spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true

spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

For shared environments, use environment variables instead of committing credentials.

### Step 4: Install Dependencies

Using Maven:

```bash
mvn clean install
```

Or using Maven Wrapper on Linux:

```bash
./mvnw clean install
```

---

## Running the Application

Run the Spring Boot application using:

```bash
mvn spring-boot:run
```

Or:

```bash
./mvnw spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

To stop the application, press:

```bash
CTRL + C
```

[Swagger](http://localhost:8080/swagger-ui/index.html)
