# Programming 5 Project

## Description
My Programming 5 Spring Boot Project.

---

## Course Information
- **Course Name:** Programming 5
- **Academic Year:** 2024-2025
- **Group:** ACS202

---

## Author
- **Name:** Michael Lukyanov
- **KdG Email Address:** Michael.Lukyanov@student.kdg.be
- **Student ID:** 0167587-68

---

## Domain Entities
The core entities of this project include:
1. **Brand**:
- Represents a clothing company with associated producers and garments.
2. **Producer**:
- Represents a manufacturer linked to a specific garment and brand.
3. **Garment**:
- Represents a piece of clothing, associated with a producer and `GarmentInfo`.
4. **GarmentInfo**:
- Represents additional details about a garment.

---

## Build and Run Instructions (CLI)
Follow these steps to build and run the application without the need for an IDE:

### Prerequisites
- **Java Development Kit (JDK):** Ensure that JDK 17 or higher is installed.
    - [Download JDK](https://www.oracle.com/java/technologies/javase-downloads.html)
- **Maven:** Install Apache Maven for dependency management.
    - [Download Maven](https://maven.apache.org/download.cgi)

### Steps to Build and Run
1. **Clone the Repository**:
   ```bash
   git clone https://gitlab.com/kdg-ti/programming-5/projects-24-25/acs202/michael.lukyanov/spring-backend.git
   cd your-repository-name
   ```

2. **Build the Project**: Run the following command in the root directory to build the project:

```bash
mvn clean install
```

3. **Run the Application**: To execute the CLI application, run:

```bash
java -jar target/your-application-name.jar
```

Replace your-application-name.jar with the actual name of the generated JAR file.

4. **Usage**: Once the application starts, open your web browser of choice and access the website through the ip address you are running it on.

### Steps to run tests



**Run all tests**
   ```bash
./gradlew test -Dspring.profiles.active=test
   ```

**Run a specific test class (e.g. BrandServiceTest)**
   ```bash
./gradlew test --tests "be.kdg.prog5.prog5project.service.BrandServiceTest" -Dspring.profiles.active=test
   ```
**Run a specific test method (e.g. BrandServiceTest.shouldUpdateCeo)**
   ```bash
./gradlew test --tests "be.kdg.prog5.prog5project.service.BrandServiceTest.shouldUpdateCeo" -Dspring.profiles.active=test
   ```



## Week 2
### HTTP Requests GET, DELETE

 - Searching for brands containing 'nike'

```
GET http://localhost:8080/api/brands/Nike HTTP/1.1
Accept: application/json
```
 - 200 OK
```
HTTP/1.1 200
Content-Type: application/json
Transfer-Encoding: chunked
Date: Tue, 04 Mar 2025 17:59:55 GMT

[
{
"id": 1,
"brandName": "Nike",
"countryOfOrigin": "United States",
"ceo": "John Donahoe"
}
]
```

- Searching for brands containing '123'

```
GET http://localhost:8080/api/brands/123
Accept: application/json
```
- 404 Not Found
```
HTTP/1.1 404 
Content-Length: 0
Date: Tue, 04 Mar 2025 18:21:02 GMT

<Response body is empty>

```

- Deleting brand with ID '1'

```
DELETE http://localhost:8080/api/brands/1 HTTP/1.1
```
- 204 No Content
```
HTTP/1.1 204 
Date: Tue, 04 Mar 2025 18:00:21 GMT

<Response body is empty>
```
- Deleting brand with ID '99'

```
DELETE http://localhost:8080/api/brands/99 HTTP/1.1
```
- 404 Not Found
```
HTTP/1.1 404 
Content-Type: application/json
Content-Length: 27
Date: Tue, 04 Mar 2025 18:11:14 GMT

Brand not found with ID: 99
Response file saved.
```

## Week 3
### HTTP Requests POST, PATCH

- Creating a brand

```
POST http://localhost:8080/api/brands
Accept: application/json
Content-Type: application/json

{
  "brandName": "Test",
  "countryOfOrigin": "Ireland",
  "ceo": "Michael"
}
```
- 201 Created
```
HTTP/1.1 201 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Wed, 05 Mar 2025 11:00:27 GMT

{
  "id": 9,
  "brandName": "Test",
  "countryOfOrigin": "Ireland",
  "ceo": "Michael"
}

```

- Creating a brand with no data

```
POST http://localhost:8080/api/brands
Accept: application/json
Content-Type: application/json

{

}
```
- 400 Bad Request
```
HTTP/1.1 400 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Wed, 05 Mar 2025 11:01:30 GMT
Connection: close

{
  "brandName": "Brand name cannot be empty",
  "countryOfOrigin": "Country of origin cannot be empty",
  "ceo": "CEO cannot be empty"
}
```

- Updating the CEO of brand with Id '1'

```
PATCH http://localhost:8080/api/brands/1
Content-Type: application/json

{
  "ceo": "New Ceo"
}
```
- 204 No Content (Success)
```
HTTP/1.1 204 
Date: Wed, 05 Mar 2025 11:02:54 GMT

<Response body is empty>
```

- Updating the CEO of brand with Id '1' with no data

```
PATCH http://localhost:8080/api/brands/1
Content-Type: application/json

{
  "ceo": ""
}

```
- 400 Bad Request
```
HTTP/1.1 400 
Content-Type: application/json
Transfer-Encoding: chunked
Date: Wed, 05 Mar 2025 11:03:30 GMT
Connection: close

{
    "ceo": "CEO cannot be empty"
}
```

## Week 4 & 5
### Users added
| EMAIL             | PASSWORD | ROLE   |
|-------------------|----------|--------|
| admin@admin.com   | 123      | ADMIN  |
| michael@gmail.com | 123      | USER   |
| matthew@gmail.com | 123      | USER   |

### Pages to access

[Public Homepage](http://localhost:8080/)

[User Inserted Brands (Login Required)](http://localhost:8080/brands)

[Brand Details Example (Login Required)](http://localhost:8080/brands/details?brandId=1)

### Role Access

 - unauthenticated user
    - Homepage
      - Sees amount of garments and brands saved by all users.
      - Cannot see button to redirect them to brands or garments.
 - Admins
    - Brands & Garments Pages
        - Sees all brands that have been created by all users.
        - Has ability to remove any brand
        - Cannot create a new brand.
    - Brand & Garment Details Pages
        - Has ability to change CEO entry.
 - Users
     - Brands & Garments Pages
        - Sees brands that has been created by the user only.
        - Has ability to create a new brand.
        - Cannot delete a brand, must contact admin.
     - Brand & Garment Details Pages
       - Has ability to change CEO entry (only if the entity is associated with them).

## Week 6
### Spring Profiles

- **test**: Used for running unit and integration tests.

## Week 8

### Code Coverage Screenshot
![Code Coverage Screenshot](codeCoverage.png)

***MVC Integration Tests***
 - BrandControllerTest

***API Integration Tests***
 - BrandsControllerTest

***Role Verification Tests***
 - BrandsControllerTest