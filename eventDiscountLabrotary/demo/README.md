# Advanced Dependency Injection & Postman Testing Lab
**Early Bird Discount Feature**

This Spring Boot application demonstrates **conditional bean creation** using `@ConditionalOnProperty` and integrates it with a REST API and automated Postman testing.

## Features Implemented

- **Conditional bean loading**: `EarlyBirdDiscountService` is only created when `feature.earlybird.enabled=true`
- **Discount logic**: 15% discount if booking is made ≥ 30 days before the event
- **Input validation**: handles invalid dates (booking after event)
- **Graceful degradation**: returns HTTP 503 when feature is disabled
- **Clean code**: constants instead of magic numbers, detailed Javadoc-style comments

## Design Decisions

- Used **constructor-based dependency injection** (best practice in modern Spring)
- Returned simple String messages (can be easily extended to JSON/DTO in future)
- Used `ChronoUnit.DAYS` for reliable date difference calculation
- Added null-checks and proper error messages for robustness

## Answers to Lab Questions

**Why did you choose constructor-based dependency injection for this lab?**  
Constructor injection is the recommended approach in Spring because:
- It makes dependencies **immutable** and required from the start
- It makes unit testing easier (can pass mocks directly)
- It clearly documents required dependencies in the constructor
- Spring officially recommends it over field injection

**What advantages do Postman pre-request and post-response scripts offer for automated testing?**
- **Pre-request scripts** allow dynamic data generation (timestamps, tokens, UUIDs, etc.) before each request
- **Post-response (test) scripts** automatically validate status codes, response body structure, headers, etc.
- Enable **end-to-end automation** — run entire collections with one click via Collection Runner
- Produce clear pass/fail results and logs — perfect for regression testing
- Easily integrable into CI/CD pipelines using Newman

**How does your application behave when the early bird feature is disabled?**  
When `feature.earlybird.enabled=false` (or missing), the `EarlyBirdDiscountService` bean is **not created**.  
The controller receives `null` for the service and returns:  