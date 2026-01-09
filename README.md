# Serenity API Challenge

Este proyecto contiene pruebas automatizadas para la API de Shazam, desarrolladas con Serenity BDD, Cucumber y Maven. El objetivo es demostrar la implementación de pruebas de API siguiendo el patrón Screenplay.

## Dependencias

Para ejecutar este proyecto, necesitarás tener instalado lo siguiente:
*   **Java JDK:** Versión 11 o superior.
*   **Maven:** Para la gestión de dependencias y la ejecución del proyecto.

Las principales dependencias del proyecto se gestionan a través de Maven y se pueden encontrar en el archivo [`pom.xml`](pom.xml):
*   **Serenity BDD:** (`serenity-core`, `serenity-cucumber`, `serenity-screenplay-rest`) para el framework de pruebas.
*   **JUnit:** Para la ejecución de las pruebas.
*   **Hamcrest:** Para aserciones.
*   **SLF4J:** Para logging.

## Instrucciones de Ejecución

1.  **Clonar el Repositorio:**
    ```sh
    git clone <URL-del-repositorio>
    cd serenity-api-challenge
    ```

2.  **Configurar API Key:**
    La clave de la API de RapidAPI se encuentra en el archivo [`src/test/java/com/challenge/api/utils/ApiConfig.java`](src/test/java/com/challenge/api/utils/ApiConfig.java). Si es necesario, reemplaza el valor de la constante `API_KEY`.

3.  **Ejecutar las Pruebas:**
    Puedes ejecutar todas las pruebas utilizando el siguiente comando de Maven. Esto ejecutará los tests y generará el informe de Serenity en el directorio `target/site/serenity/`.

    ```sh
    mvn clean verify
    ```

4.  **Ver el Informe:**
    Abre el archivo `target/site/serenity/index.html` en tu navegador para ver un informe detallado de la ejecución de las pruebas.

## Decisiones de Diseño y Arquitectura

El proyecto se ha estructurado siguiendo las mejores prácticas para pruebas automatizadas de API, con un enfoque en la legibilidad, mantenibilidad y escalabilidad.

### Patrón Screenplay

La arquitectura principal se basa en el **Patrón Screenplay**, una forma de escribir pruebas de aceptación de alta calidad que fomenta buenos hábitos de codificación.

*   **Actores (`Actor`):** Representan a los usuarios que interactúan con el sistema. En este caso, el actor `Jhorman` interactúa con la API de Shazam (ver [`GetSongsStepDefinitions`](src/test/java/com/challenge/api/stepdefinitions/GetSongsStepDefinitions.java)).
*   **Habilidades (`Abilities`):** Son las capacidades que tiene un actor. Aquí, el actor tiene la habilidad de llamar a una API REST, proporcionada por [`CallAnApiAbility`](src/test/java/com/challenge/api/abilities/CallAnApiAbility.java).
*   **Tareas (`Tasks`):** Representan las acciones que un actor realiza. Por ejemplo, [`GetSongDetails`](src/test/java/com/challenge/api/tasks/GetSongDetails.java) encapsula la lógica para solicitar los detalles de una canción.
*   **Preguntas (`Questions`):** Se utilizan para hacer aserciones sobre el estado del sistema después de que un actor realiza una tarea. Por ejemplo, [`AlbumNameQuestion`](src/test/java/com/challenge/api/questions/AlbumNameQuestion.java) verifica el nombre del álbum en la respuesta.

Este patrón mejora la legibilidad del código de prueba y facilita su reutilización, ya que las tareas y preguntas se pueden combinar de diversas maneras para crear nuevos escenarios.

### Behavior-Driven Development (BDD)

Se utiliza Cucumber para implementar BDD. Los escenarios de prueba se escriben en lenguaje Gherkin en los archivos `.feature` ([`getSongs.feature`](src/test/resources/features/getSongs.feature)). Esto permite que tanto los perfiles técnicos como los no técnicos entiendan el comportamiento que se está probando.

### Estructura del Proyecto

El proyecto sigue la estructura estándar de Maven, separando claramente el código de la aplicación (en este caso, inexistente) del código de prueba.

*   `src/test/java`: Contiene todo el código de prueba en Java.
    *   `com/challenge/api/abilities`: Habilidades de los actores.
    *   `com/challenge/api/models`: Clases POJO para mapear las respuestas JSON.
    *   `com/challenge/api/questions`: Clases para realizar aserciones sobre las respuestas.
    *   `com/challenge/api/runners`: Clases para ejecutar los tests de Cucumber.
    *   `com/challenge/api/stepdefinitions`: "Glue code" que conecta los pasos de Gherkin con el código Java.
    *   `com/challenge/api/tasks`: Tareas que realizan los actores.
    *   `com/challenge/api/utils`: Clases de utilidad, como la configuración de la API.
*   `src/test/resources`: Contiene los archivos de características (`.feature`) y otros recursos necesarios para las pruebas.