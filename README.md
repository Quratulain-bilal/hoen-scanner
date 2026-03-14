# Hoen Scanner

A travel search microservice built with [Dropwizard](https://www.dropwizard.io/) that allows users to search for rental cars and hotels across multiple cities. Inspired by travel aggregators like Skyscanner, this service provides a simple REST API to query available accommodations and vehicle rentals.

## Table of Contents

- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [API Reference](#api-reference)
- [Testing](#testing)
- [Data Format](#data-format)

## Overview

Hoen Scanner is a lightweight Java microservice that:

- Loads rental car and hotel listings from JSON data files at startup
- Exposes a RESTful POST endpoint for searching listings by city
- Returns filtered results in JSON format
- Supports case-insensitive city searches

## Tech Stack

| Technology | Purpose |
|------------|---------|
| **Java 17** | Programming language |
| **Dropwizard 4.0.2** | RESTful web framework |
| **Jackson** | JSON serialization/deserialization |
| **Jersey** | JAX-RS implementation for REST endpoints |
| **Jetty** | Embedded HTTP server |
| **Maven** | Build and dependency management |

## Project Structure

```
hoen-scanner/
├── config.yml                                  # Server configuration
├── pom.xml                                     # Maven build configuration
├── src/
│   ├── main/
│   │   ├── java/com/hoenscanner/
│   │   │   ├── HoenScannerApplication.java     # Application entry point
│   │   │   ├── HoenScannerConfiguration.java   # Dropwizard configuration
│   │   │   ├── api/
│   │   │   │   ├── Search.java                 # Search request model
│   │   │   │   └── SearchResult.java           # Search result model
│   │   │   └── resources/
│   │   │       └── SearchResource.java         # REST endpoint
│   │   └── resources/
│   │       ├── banner.txt                      # Startup banner
│   │       ├── hotels.json                     # Hotel listings data
│   │       └── rental_cars.json                # Rental car listings data
│   └── test/
│       └── java/com/hoenscanner/              # Test directory
└── target/                                     # Build output
```

## Prerequisites

- **Java Development Kit (JDK) 17** or higher
- **Maven 3.8+** (or use the included Maven Wrapper)

## Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd hoen-scanner
```

### 2. Build the Project

Using the Maven Wrapper (no Maven installation required):

```bash
./mvnw clean package
```

Or with Maven installed:

```bash
mvn clean package
```

### 3. Run the Application

```bash
java -jar target/hoen-scanner-1.0-SNAPSHOT.jar server config.yml
```

You should see the following banner in the logs:

```
====================================
   Welcome to Hoen Scanner!
====================================
```

The application will start on:
- **Application server:** `http://localhost:8080`
- **Admin server:** `http://localhost:8081`

## API Reference

### Search Listings

Search for rental cars and hotels by city.

**Endpoint:** `POST /search`

**Content-Type:** `application/json`

**Request Body:**

```json
{
  "city": "petalborough"
}
```

| Field | Type | Description |
|-------|------|-------------|
| `city` | string | The city name to search for (case-insensitive) |

**Response:** `200 OK`

```json
[
  {
    "city": "petalborough",
    "kind": "rental_car",
    "title": "Budget Car Rental Petalborough"
  },
  {
    "city": "petalborough",
    "kind": "hotel",
    "title": "The Grand Petalborough Hotel"
  }
]
```

| Field | Type | Description |
|-------|------|-------------|
| `city` | string | City where the listing is located |
| `kind` | string | Type of listing: `rental_car` or `hotel` |
| `title` | string | Name of the rental car service or hotel |

**No results found:** Returns an empty array `[]`

## Testing

### Using cURL

```bash
# Search for listings in Petalborough
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "petalborough"}'

# Search for listings in Rustburg
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "rustburg"}'

# Search for listings in Shaleport
curl -X POST http://localhost:8080/search \
  -H "Content-Type: application/json" \
  -d '{"city": "shaleport"}'
```

### Using Postman

1. Set request method to **POST**
2. Enter URL: `http://localhost:8080/search`
3. Go to **Body** tab, select **Raw** and **JSON**
4. Enter the request body, e.g., `{"city": "petalborough"}`
5. Click **Send**

### Available Cities

| City | Rental Cars | Hotels | Total Results |
|------|:-----------:|:------:|:-------------:|
| `petalborough` | 3 | 3 | 6 |
| `rustburg` | 3 | 3 | 6 |
| `shaleport` | 3 | 3 | 6 |

## Data Format

The application loads data from two JSON files located in `src/main/resources/`:

**`rental_cars.json`** — Contains rental car listings with fields: `city`, `kind` (`rental_car`), and `title`.

**`hotels.json`** — Contains hotel listings with fields: `city`, `kind` (`hotel`), and `title`.

Both files are loaded and merged into a single searchable list when the application starts.
