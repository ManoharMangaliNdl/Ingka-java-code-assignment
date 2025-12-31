# Questions

Here we have 3 questions related to the code base for you to answer. It is not about right or wrong, but more about
what's the reasoning behind your decisions.

1. In this code base, we have some different implementation strategies when it comes to database access layer and
   manipulation. If you would maintain this code base, would you refactor any of those? Why?

**Answer:**

``` Current quarkus implementation require more detailed coding (like base level). With implementation of open source frameworks like Spring JPA, we can reduce lot of boilerplate code and make code simple and more readable.```

----

2. When it comes to API spec and endpoints handlers, we have an Open API yaml file for the `Warehouse` API from which we
   generate code, but for the other endpoints - `Product` and `Store` - we just coded directly everything. What would be
   your thoughts about what are the pros and cons of each approach and what would be your choice?

**Answer:**

``` With help of SWagger, we can generate more detailed/similar document within the code (Controller layer) and provides additional features to execute/trigger endpoints with inputs and can add uthorization as well for testing endpoints ```

----

3. Given that you have limited time and resources for implementing tests for this project, what would be your
   approach/plan implementing those? Why?

**Answer:**

``` Ensure Automation is also part of story delivery. This helps to reduce time to test and improves code quality of whatever we have delivered ```
