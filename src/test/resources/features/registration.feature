@regression @registration
#User story
#En tant que visiteur, je veux créer un compte afin de pouvoir commander.
#Critères d'acceptation
#• AC1 : formulaire valide : je suis redirigé vers la page de connexion et peux me connecter avec mes
#nouveaux identifiants.
#• AC2 : un email déjà utilisé est refusé (« A customer with this email address already exists. »).
#• AC3 : le mot de passe doit faire au moins 8 caractères et contenir majuscule, minuscule, chiffre et
#symbole.
#• AC4 : tous les champs marqués obligatoires doivent être remplis.
#Note du PO : Un email ne peut être enregistré qu'une seule fois : vos tests doivent pouvoir tourner
#100 fois de suite

Feature: Practicesoftwaretesting.com - Register new client

  Background:
    Given I am on the Registration page

    # Two When/Then blocks on purpose: this scenario covers a single flow, and logging in
    # with the new credentials is the proof that the registration form really created the account.
    # It cannot be set up through the API, otherwise it would no longer test the form.
  @TOOL-112
  Scenario: Register a new customer and log in with the new account
    When I register with valid information
    Then I should be redirected to the login page
    When I log in with my new credentials
    Then I should see my name in the menu

  @TOOL-112
  Scenario: Register with an already used email address
    Given a customer is already registered
    When I register with an existing email address
    Then I should see an error message "A customer with this email address already exists."

  @TOOL-112
  Scenario Outline: Register with invalid password - '<rule>'
    Given all registration fields are filled in except the password
    When I try to register with the password '<password>'
    Then I should see an error message on the password field
    And the criterion '<unmetCriterion>' should be marked as not satisfied
    And I should stay in the Registration page

    Examples:
      | rule         | password | unmetCriterion                               |
      | too short    | Ab1!cde  | Be at least 8 characters long                |
      | no uppercase | abcd12!x | Contain both uppercase and lowercase letters |
      | no lowercase | ABCD12!X | Contain both uppercase and lowercase letters |
      | no digit     | Abcdef!x | Include at least one number                  |
      | no symbol    | Abcd1234 | Have at least one special symbol             |


  @TOOL-112
  Scenario Outline: Register without the required field '<field>'
    Given all registration fields are filled in except '<field>'
    When I try to register
    Then I should see the error '<errorMessage>' on the '<field>' field
    And I should stay in the Registration page

    Examples:
      | field        | errorMessage              |
      | first-name   | First name is required    |
      | last-name    | Last name is required     |
      | dob          | Date of Birth is required |
      | country      | Country is required       |
      | postal_code  | Postcode is required      |
      | house_number | House number is required  |
      | street       | Street is required        |
      | city         | City is required          |
      | state        | State is required         |
      | phone        | Phone is required.        |
      | email        | Email is required         |
      | password     | Password is required      |


