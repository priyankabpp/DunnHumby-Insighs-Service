# Campaign Clicks API
Java 21 + Spring Boot sample for the campaign insights design.

## Endpoint
`GET /ad/{campaignId}/clicks?from=2026-12-01T00:00:00Z&to=2026-12-02T00:00:00Z`

Counts **unique customers** who clicked the campaign. `from` is included and `to` is excluded. Uses a simple layered design:
- Controller: handles HTTP request
- Service: validates and applies business rules
- Repository: runs the database query
- DTO: defines response
- Tenant resolver: keeps tenant lookup separate

## Local demo tenant header
For simple local testing, the project uses `X-Tenant-Id`. This is a demo only. In production, replace `HeaderTenantIdResolver` with a resolver that reads the tenant from the authenticated JWT/security principal and check campaign access. Never trust a caller-provided tenant header in production.

## Run
Requirements: JDK 21 and Maven 3.9+.
```bash
mvn spring-boot:run
```
The app uses H2 in-memory DB and loads sample click rows.
```bash
curl -H "X-Tenant-Id: retailer-abc" "http://localhost:8080/ad/campaign-789/clicks?from=2026-12-01T00:00:00Z&to=2026-12-02T00:00:00Z"
```
Expected count: `2` (customer-1 clicked twice but is counted once; customer-2 is counted once).

Run tests: `mvn test`

## PostgreSQL profile
Create a PostgreSQL database, then set:
```bash
export SPRING_PROFILES_ACTIVE=postgres
export DB_URL=jdbc:postgresql://localhost:5432/campaign_insights
export DB_USERNAME=campaign_user
export DB_PASSWORD=change_me
mvn spring-boot:run
```
For production, use Flyway/Liquibase migrations rather than Hibernate schema updates.

## Design notes
- `COUNT(DISTINCT customer_id)` implements the unique-customer metric.
- Query filters by tenant, campaign, event type and event time.
- `Instant` keeps time values clear and timezone-safe.
- Service validates `from < to` before database access.
- Request ID is returned for tracing.
- Add production JWT auth, campaign authorization, rate limits, bounded time range, OpenAPI, metrics and PostgreSQL integration tests before production.

## Push to GitHub
1. Unzip this project.
2. On GitHub, click **New repository**, name it `campaign-clicks-api`. Do not add a README (this project already has one).
3. Open Terminal in the unzipped `campaign-clicks-api` folder.
4. Run (replace username with yours):
```bash
git init
git add .
git commit -m "Add campaign clicks API"
git branch -M main
git remote add origin https://github.com/YOUR_GITHUB_USERNAME/campaign-clicks-api.git
git push -u origin main
```
5. Refresh the GitHub page and confirm `README.md`, `pom.xml` and `src` are visible.

If Git needs your identity:
```bash
git config --global user.name "Your Name"
git config --global user.email "your-email@example.com"
```
Then repeat the commit and push.

GitHub repo description: `Spring Boot campaign clicks API with unique customer counting and layered design.`
