Feature: Price API
  Queremos obtener el precio aplicable según marca, producto y fecha de aplicación


  Background:
    Given Endpoint disponible

  Scenario: Obtener un precio valido
    And La marca es 1
    And El producto es 35455
    And La fecha es "2020-06-14 10:00"
    When Realizo la peticion
    Then La respuesta es OK
    And La respuesta tiene un precio
    And El precio es 35.50

  Scenario: Obtener un precio valido
    And La marca es 1
    And El producto es 35455
    And La fecha es "2020-06-14 16:00"
    When Realizo la peticion
    Then La respuesta es OK
    And La respuesta tiene un precio
    And El precio es 25.45

  Scenario: Obtener un precio valido
    And La marca es 1
    And El producto es 35455
    And La fecha es "2020-06-14 21:00"
    When Realizo la peticion
    Then La respuesta es OK
    And La respuesta tiene un precio
    And El precio es 35.50

  Scenario: Obtener un precio valido
    And La marca es 1
    And El producto es 35455
    And La fecha es "2020-06-15 10:00"
    When Realizo la peticion
    Then La respuesta es OK
    And La respuesta tiene un precio
    And El precio es 30.50

  Scenario: Obtener un precio valido
    And La marca es 1
    And El producto es 35455
    And La fecha es "2020-06-16 21:00"
    When Realizo la peticion
    Then La respuesta es OK
    And La respuesta tiene un precio
    And El precio es 38.95

  Scenario: Obtener un precio no valido
    And La marca es 99
    And El producto es 9999
    And La fecha es "2020-06-15 10:30"
    When Realizo la peticion
    Then La respuesta debe ser SIN CONTENIDO
    And El cuerpo de la respuesta debe estar vacío