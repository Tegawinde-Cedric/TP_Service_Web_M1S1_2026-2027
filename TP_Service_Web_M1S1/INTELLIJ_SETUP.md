# Configuration IntelliJ IDEA

- Project SDK : JDK 17 (ex. `~/.jdks/openjdk-17.0.2`)
- Maven home : **Use Maven wrapper** (`./mvnw`, Maven 3.9.9)
- Runner JRE : Project JDK
- Maven → Runner → JRE : **Project JDK**
- Maven → Importing → JDK for importer : **Project JDK**
- Build Tools → Maven → Importing : garder les défauts
- Après clone : **Reload All Maven Projects** dans l'onglet Maven
- Vérification CLI : `./mvnw clean compile package -DskipTests`
