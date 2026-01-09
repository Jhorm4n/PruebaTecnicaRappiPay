@FUNBACK
Feature: Detectar canción por fragmento de audio
    Como desarrollador que integra la API de Shazam
    Quiero probar la funcionalidad de detección de canciones mediante fragmentos de audio
    Para asegurarme de que la integración funciona correctamente

  Scenario: Detectar una canción enviando texto plano
    Given que tengo acceso a la API de Shazam
    When envío un payload de texto plano para detectar una canción
    Then la respuesta debe tener el código de estado 200
    #And la respuesta debe contener información de la canción detectada
