@Clockify
  Feature: Clockify
    #********************* Workspace: Get all my Workspaces ***************************
    @Workspace_get
    Scenario Outline:  Get All my workspaces
      Given I have an apikey successfully generated
      When I perform a '<operation>' to '<entity>' endpoint with the '<jsonName>' and ''
      Then status code <statusCode> is obtained
      And I get info of my workspace

      Examples:

        |operation |entity    | jsonName        | statusCode|
        |GET       |WORKSPACE | getAllMyWorkspace| 200       |

#********************* Project: Get all projects on workspace  ***************************
    @Project_getAll_plus
    Scenario Outline:  Get All Project
      Given I have an apikey successfully generated
      When I perform a 'GET' to 'WORKSPACE' endpoint with the 'getAllMyWorkspace' and ''
      And I get info of my workspace
      When I perform a '<operation>' to '<entity>' endpoint with the '<jsonName>' and ''
      Then status code <statusCode> is obtained
      And I get info of projects

      Examples:
        |operation |entity | jsonName | statusCode|
        |GET      |ALLPROJECT | allProjects  | 200    |

#**************************  POST Add a new project  *************************************
    @Project_add
    Scenario Outline:  Add new project
    Given I have an apikey successfully generated
      When I perform a 'GET' to 'WORKSPACE' endpoint with the 'getAllMyWorkspace' and ''
      And I get info of my workspace
      And I have enable the name <projectName>
      When I perform a '<operation>' to '<entity>' endpoint with the '<jsonName>' and ''
      Then status code <statusCode> is obtained
      And I get Id of new project

      Examples:

        |operation |entity    | jsonName | statusCode|  projectName|
        |POST      |PROJECT | addProject | 201       |  TP_API_EBPG|

#**************************  GET Find project by ID  *************************************
    @Project_FindById
    Scenario Outline:  Find project by ID
      Given I have an apikey successfully generated
      When I perform a 'GET' to 'WORKSPACE' endpoint with the 'getAllMyWorkspace' and ''
      And I get info of my workspace
      And I have enable the name <projectName>
      When I perform a 'POST' to 'PROJECT' endpoint with the 'addProject' and ''
      And I get Id of new project
      When I perform a '<operation>' to '<entity>' endpoint with the '<jsonName>' and ''
      Then status code <statusCode> is obtained
      And I compare the name's project

      Examples:
        |operation |entity    | jsonName | statusCode   |  projectName|
        |GET       |PROJECT  | findProject | 200       |  TP_EBPG_API|

#**************************  PUT Project  *************************************************
    @Project_UpdateById
    Scenario Outline:  PUT Project hourly-rate
      Given I have an apikey successfully generated
      When I perform a 'GET' to 'WORKSPACE' endpoint with the 'getAllMyWorkspace' and ''
      And I get info of my workspace
      And I have enable the currencies '<currencies>'
      When I perform a '<operation>' to '<entity>' endpoint with the '<jsonName>' and ''
      Then status code <statusCode> is obtained

      Examples:
        |operation |entity    | jsonName | statusCode   |  currencies|
        |PUT       |PROJECT  | updateProject | 200      |       USD|


#****400 Bad Request → Si el body está mal formado o falta algún campo.
#    401 Unauthorized → Si el API Key es inválido.
#    404 Not Found → Si el workspaceId no existe.
# ********************************************************************
#    Scenario Outline:  Get client for workspaces
#      Given I have an apikey successfully generated <token>
#      When I perform a 'GET' to 'WORKSPACE' endpoint with the 'getAllMyWorkspace' and ''
#      Then status code 200 is obtained
#      And workspace is obtained
#      And I have a client name <name>
#      When I perform a 'POST' to '<entity>' endpoint with the 'addClient' and ''
#      Then status code 201 is obtained
#      And the client name is <name>
#
#      Examples:
#        |operation |entity    | jsonName        | statusCode|  name |
#        |GET       |CLIENT    | getClientForWorkspace| 200  |newClient1|


