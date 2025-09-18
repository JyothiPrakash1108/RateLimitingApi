🚀 Quote API with Rate Limiting (Spring Boot + Bucket4j)
📌 Objective

A simple REST API built with Spring Boot that returns random inspirational quotes.
To prevent abuse, the API enforces IP-based rate limiting (applied only to /api/* endpoints).
Swagger UI is excluded from rate limiting so you can test the API easily.

🔧 Features

GET /api/quote → Returns a random inspirational quote.

Rate limiting: Each IP can make 5 requests per minute to /api/*.

If the limit is exceeded → API returns 429 Too Many Requests.

Logs each request (IP + allowed/blocked).

In-memory implementation (no database required).

Swagger UI for easy testing in the browser.

🛠️ Tech Stack

Java 17+

Spring Boot

Bucket4j (for rate limiting)

Springdoc OpenAPI (Swagger UI)

Maven

▶️ Setup Instructions
1. Clone or Download the Project
   git clone https://github.com/your-username/quote-api.git
   cd quote-api
   Or unzip the project folder.
2. Build & Run the Application
   mvn clean install
   mvn spring-boot:run
3. 🌐 API Usage
   ✅ Get a Random Quote 
   Request:
   curl http://localhost:8080/api/quote
   Response:
   {"quote":"The only way to do great work is to love what you do. - Steve Jobs"}
   📖 Swagger UI

Swagger UI is excluded from rate limiting.
Once the application is running, open:

👉 http://localhost:8080/swagger-ui.html

or
👉 http://localhost:8080/swagger-ui/index.html