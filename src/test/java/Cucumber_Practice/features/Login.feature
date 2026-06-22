Feature:User Account Creation
  Scenario Outline:User Account Creation
    Given A Registraion pahe
    When User enters "<Username>" and "<email>"
    Then Register to the page
    Examples:
    |Username|email|
    |rohini  |rohinipitta189@gmail.com|

Scenario:
  Given A Login page
  When User enters
  |rohith|
  |rohinith@123@gmail.com|

  Then login  to the page
