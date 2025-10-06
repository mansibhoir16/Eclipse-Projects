Feature: Validating Place API's

Scenario: Verify if place is successfully added using AddPlaceAPI

Given Add place Payload
When User calls "AddPlaceAPI" with Post http request
And The API call is success with status code 200
Then "status" in the response body is "OK"
And "scope" in the response body is "APP"