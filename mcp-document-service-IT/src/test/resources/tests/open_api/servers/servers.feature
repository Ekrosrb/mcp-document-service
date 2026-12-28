Feature: OpenAPI description servers

  Scenario: The server URL does not depend on the host of the request
    When I send a GET request to "/v3/api-docs"
    Then the response status is 200
    And the response body at "$.servers" matches "expected/responses/servers.json"
