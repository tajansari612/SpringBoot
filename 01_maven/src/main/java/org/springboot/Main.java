package org.springboot;

//Maven (Apache Maven) is the most widely used build automation and project management tool in Java development.
//Without Maven, adding a library (like a database driver or a testing framework) to a Java project
//requires manually downloading .jar files, figuring out which other .jar files they depend on,
// adding them to your project's classpath, and repeating that process whenever you want to update
// a version or share the project with a teammate. Maven automates all of that.

//1. The Core of Maven: pom.xml
//Every Maven project is controlled by a single XML file at the root of the project called pom.xml (Project Object Model).
// It acts as the blueprint for your project, defining:
//Project Metadata: Who owns it (groupId), its name (artifactId), and its version (version).
//Dependencies: External libraries your code needs to run.
//Plugins & Build Settings: Which Java version to use and how to package the final app (e.g., as a .jar or .war file).

//XML
//<project>
//    <!-- Your Project's Identity -->
//    <groupId>com.example</groupId>
//    <artifactId>my-web-app</artifactId>
//    <version>1.0.0</version>
//
//    <!-- External Libraries -->
//    <dependencies>
//        <dependency>
//            <groupId>org.junit.jupiter</groupId>
//            <artifactId>junit-jupiter</artifactId>
//            <version>5.10.2</version>
//            <scope>test</scope> <!-- Only needed for testing -->
//        </dependency>
//    </dependencies>
//</project>


//2. What Maven Actually Does For You
//Dependency Management
//When you declare a library in pom.xml, Maven automatically downloads it from Maven Central (a massive online repository
// of Java libraries) and saves it to a local cache on your computer (usually ~/.m2/repository).
//Even better, it handles transitive dependencies: if Library A requires Library B and Library C, Maven automatically
//downloads all three.

//Standardized Project Structure
//Maven enforces a "Convention over Configuration" philosophy. Almost every Maven project in the world uses the exact
//same folder layout, which means you can open a brand-new Java project and instantly know where everything is:

//my-app/
//        ├── pom.xml                  # Project configuration
//├── src/
//        │   ├── main/
//        │   │   ├── java/            # Your application source code
//│   │   └── resources/       # Config files, images, SQL scripts
//│   └── test/
//        │       ├── java/            # Unit and integration tests
//│       └── resources/       # Test-specific config files
//└── target/                  # Generated output (compiled code & .jar files)


//The Build LifecycleMaven breaks building software into standardized, sequential phases. When you run a later phase,
//Maven automatically runs every phase before it:
// Command                 What It Does
// mvn clean               Deletes the target/ folder to remove old compiled files.
// mvn compile             Compiles your .java source code into bytecode.
// mvn test                Compiles and runs your automated unit tests (e.g., JUnit).
// mvn package             Bundles your compiled code into a distributable .jar or .war file.
// mvn install             Packages the app and installs it into your local .m2 repository so other local projects can use it.


//Effective/super pom:
//The Effective POM is the complete, final pom.xml configuration that Maven actually uses when building your project.
//Your project's own pom.xml is usually short because it inherits hidden defaults, plugins, and dependency versions
//from Maven's Super POM and any Parent POM (like spring-boot-starter-parent).
//The Effective POM merges all of those layers together into one single view.
public class Main {
    public static void main(String[] args) {
    }
}