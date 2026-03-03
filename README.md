Design Choices for EarlyBirdDiscountService

The EarlyBirdDiscountService was designed with a clear separation of concerns in mind. The service is responsible only for business logic — specifically, calculating whether a booking qualifies for an early bird discount based on the number of days between the booking date and the event (or release) date.

* Answers to other questions: 
1. Because dependencies can be marked as final, ensuring they are not changed after object creation. Also it is much easier to create mock tests
2. Pre request allows logging or setting up dynamic data before a request is sent. Post request does things like automatically validating response statuses and etc.
3. My application return an error string ensuring that the user knows our service is disabled
4. I had no experience with spring configs and creating automatic postman tests so those were new