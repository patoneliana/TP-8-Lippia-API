@Workspace
Feature: Workspace

  @GetAllMyWorkspaces
  Scenario Outline: Get All My Workspaces
    Given An account created in Clockify and x-api-key '<token>' generated
    When I perform a '<operation>' to '<entity>' endpoint with the '<jsonName>' and ''
    Then status code <statusCode> is obtained

    Examples:
      | operation | entity    | jsonName         | statusCode | token                                            |
      | GET       | WORKSPACE | getAllWorkspaces | 200        | MGNkNjQxYjItNzU5ZC00MmExLWEwYmEtZjdhMjUyYTNhNzRj |