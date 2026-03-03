# LAB Java | Advanced DI & Postman Power-Up


---

## Documentation

### Why did you choose constructor-based DI for this lab?

In `DiscountController`, the `EarlyBirdDiscountService` is injected through the constructor:

```java
public DiscountController(EarlyBirdDiscountService earlyBirdDiscountService) {
    this.earlyBirdDiscountService = earlyBirdDiscountService;
}
```

Constructor-based DI was chosen for three concrete reasons:

1. **The dependency is mandatory.** The controller cannot work without the service — every request to `/earlybird/api/discount` calls `earlyBirdDiscountService.discount(...)`. Declaring it in the constructor makes that requirement explicit and causes the app to fail fast at startup if the bean is missing, rather than throwing a `NullPointerException` at runtime.
2. **The field can be `final`.** Assigned once in the constructor, it cannot be accidentally reassigned, making the controller's state immutable after construction.
3. **Unit testing is straightforward.** You simply pass a mock `EarlyBirdDiscountService` directly into the constructor — no Spring context or `@InjectMocks` needed.

---

### What advantages do Postman pre-request and post-response scripts offer for automated testing?

**Pre-request scripts** run before the HTTP request is sent:

- **Dynamic date generation** — Instead of hard-coding `eventDate=2025-06-30` (which eventually falls inside the 30-day window and silently breaks the test), a script can compute dates relative to today and store them as environment variables, keeping tests valid forever.
- **Environment preparation** — `baseUrl`, tokens, or flags can be validated before the request runs.
- **Traceability** — Console logs make it easy to track which request is running during a collection run.

**Post-response scripts** run after the response arrives:

- **Automated assertions** — Assert the exact HTTP status, verify the body contains `"I got discount 15%!"`, and confirm the raw `-1` sentinel never leaks to the client.
- **Regression safety** — Scripts run identically every time, catching bugs a manual check would miss.
- **CI/CD integration** — Collections with scripts run headlessly via Newman, making them part of an automated pipeline.

---

### How does your application behave when the early bird feature is disabled?

The bean is conditional in `DiscountFeatureConfig`:

```java
@Bean
@ConditionalOnProperty(name = "feature.earlybird.enabled")
public EarlyBirdDiscountService earlyBirdDiscountService() {
    return new EarlyBirdDiscountService();
}
```

When `feature.earlybird.enabled=false`, Spring does **not** create the bean. Because `DiscountController` requires it via constructor injection (non-optional), the **application fails to start** with a `NoSuchBeanDefinitionException`. The `isEnabled` flag check inside the controller (`return "Service does not work!"`) is only reached if the property is `true` at startup. The cleanest fix would be injecting `Optional<EarlyBirdDiscountService>` so the app starts in both states and returns an HTTP `503` when the feature is off.

---

### What are some challenges you faced when integrating advanced DI with API testing?

1. **Startup failure with the bean missing.** Setting `feature.earlybird.enabled=false` crashes the app at startup because of the non-optional constructor parameter, making it impossible to test the disabled path live without refactoring to `Optional<EarlyBirdDiscountService>`.

2. **A logic bug in the discount condition.** In `EarlyBirdDiscountService`, the condition `daysBetwwen <= 30` applies the discount when the booking is *close* to the event — the opposite of the early-bird intent. The correct condition is `daysBetwwen >= 30`. Postman post-response assertions (expecting a discount 45 days ahead) were the clearest way to catch this inversion.

3. **Date arithmetic inaccuracy.** Mixing `getDays()`, `getMonths() * 30`, and `getYears() * 365` from a `Period` produces wrong totals near month/year boundaries. `ChronoUnit.DAYS.between(dateBooked, dateEvent)` is simpler and exact. Boundary-date Postman tests (29, 30, and 31 days apart) exposed this.

4. **Stale hard-coded dates.** Dates like `eventDate=2025-06-30` become invalid over time. A pre-request script that always computes dates dynamically solves this without manual maintenance.

5. **Environment management.** Toggling between enabled/disabled required a server restart and a Postman environment switch — easy to forget, producing misleading test results.

---
*This documentation was generated with the assistance of Claude (Anthropic).*