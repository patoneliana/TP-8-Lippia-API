#@Workspace
#Feature: Workspace
#
#  @getAllMyWorkspaces
#  Scenario Outline: Get All My Workspaces
#    Given base url https://api.clokify.me/api
#    And endpoint /v1/workspaces
#    And header x-api-key = MGNkNjQxYjItNzU5ZC00MmExLWEwYmEtZjdhMjUyYTNhNzRj
#    When execute method GET
#    Then the status code should be 200
#    * print response
#
##  Scenario Outline: Get All My Workspaces
##    Given An account created in Clockify and x-api-key '<token>' generated
##    When I perform a '<operation>' to '<entity>' endpoint with the '<jsonName>' and ''
##    Then status code <statusCode> is obtained
#
#    Examples:
#      | operation | entity    | jsonName         | statusCode | token                                            |
#      | GET       | WORKSPACE | getAllWorkspaces | 200        | MGNkNjQxYjItNzU5ZC00MmExLWEwYmEtZjdhMjUyYTNhNzRj |