# Weather demo (event-driven)

```
POST /weather-requests        Artemis topic        GET /weather
request-api  ----------->  topic.abhay.weather  ----------->  weather-worker
   :8080          (pub/sub JMS)        :8081            |  ^
                                                          v  |
                                              Open-Meteo API + MariaDB
```

The producer and consumer never call each other directly — they only exchange
city names through the Artemis topic, so either side can be down or replaced
without affecting the other.

## Run

Set the env vars from each project's `.env.example`, then:

- `cd request-api && ./mvnw spring-boot:run` — needs `ARTEMIS_HOST`, `ARTEMIS_USER`, `ARTEMIS_PASSWORD`
- `cd weather-worker && ./mvnw spring-boot:run` — needs the same plus `DB_HOST`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`

Requires a running ActiveMQ Artemis broker (native mode, port 61616) and MariaDB.

Interactive API docs (Swagger UI): http://localhost:8080/swagger-ui.html and
http://localhost:8081/swagger-ui.html once the apps are running.

## Example

```sh
curl -X POST http://localhost:8080/weather-requests \
  -H "Content-Type: application/json" -d '{"city":"Tampere"}'
```
