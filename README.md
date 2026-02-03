# Starship Range Service

In a galaxy far, far away DEFA has set its sights on a bold new venture: entering the interstellar charger market. Before investing billions of credits, they need to understand how far different Star Wars starships can realistically travel on a single charge.

Luckily, a public archive with data of most starship on the market (SWAPI) is available to us. All we need to do is to use that data to calculate the range for any given starship. Through extensive RnD we found the formula for starship range to be:

$$range = \frac{\text{MGLT}^2}{length \times hyperdriveRating}$$

where 
* `MGLT`: The Maximum number of Megalights this starship can travel in a standard hour. A "Megalight" is a standard unit of distance.
* `hyperdrive_rating`: The class of this starships hyperdrive.
* `length`: The length of this starship in meters.
## Your task
The service acts as an api wrapper around the SWAPI api. For any given starship it computes and returns the range.

This codebase contains 2 bugs. Your task is to make the implementation correct so that all tests pass.

Note: the tests are correct.

## Technical Stack

- Java 21
- Quarkus
- JUnit 5
- RestAssured
- Mockito
