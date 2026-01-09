Feature: Probar la API de Shazam
    Como desarrollador que integra la API de Shazam
    Quiero probar las funcionalidades de búsqueda y detalles de canciones
    Para asegurarme de que la integración funciona correctamente


  @FUNBACK
  Scenario Outline: Obtener detalles de una canción específica
  Given que tengo acceso a la API de Shazam
  When quiero solicitar la información de la canción con <id_cancion>
  Then la respuesta debe tener el código de estado <codigo_estado_esperado>
  And la respuesta debe incluir el título de la canción <nombre_album>

    Examples:
      | id_cancion  | nombre_album        |codigo_estado_esperado|
      | "1217912247"| "Humanz (Deluxe)"   |                 200|

  @FUNBACK
  Scenario Outline: Cancion que no exista en la base de datos
    Given que tengo acceso a la API de Shazam
    When quiero solicitar la información de la canción con <id_cancion>
    Then la respuesta debe tener el código de estado <codigo_estado_esperado>
    And la respuesta debe incluir el título de la respuesta <titulo_respuesta> con el código <code> y estado <status>

    Examples:
      | id_cancion |     codigo_estado_esperado| titulo_respuesta   |  code  |status|
      | "12179122" |                         200|"Resource Not Found"|  "40400" |"404"|
