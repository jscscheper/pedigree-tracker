# Pedigree Tracker Web Application

![Java](https://img.shields.io/badge/Java-11-orange?logo=openjdk)
![Gradle](https://img.shields.io/badge/Gradle-6.7-02303A?logo=gradle)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.0-green)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql)
![License](https://img.shields.io/badge/License-GPL--3-blue)

This tool is developed by Jamie Scheper and Martijn van der Werff.

---

A web-based tool for building and visualizing pedigrees with disease probability calculations. Based on the detection of a diseased individual, the tool calculates inheritance probabilities for the entire offspring. Built on [pedigreejs](https://github.com/tcarver/PedigreJS), an interactive graphical pedigree builder.

## Features

- Interactive pedigree builder - Create and edit family pedigrees with an intuitive graphical interface
- Disease probability calculation - Automatically calculate inheritance probabilities based on detected diseased individuals
- User account system - Register and save multiple pedigrees
- Data persistence - Pedigrees stored in MySQL database
- Export capabilities - Save and share pedigree visualizations

## Project structure

```
pedigree-builder/
├── src/
│   ├── main/
│   │   ├── java/nl/bioinf/     # Java backend (servlets, models, controllers)
│   │   ├── resources/          # SQL scripts and configuration
│   │   └── webapp/             # Frontend assets
│   │       ├── WEB-INF/        # Thymeleaf templates and web config
│   │       ├── css/            # Stylesheets
│   │       ├── js/             # JavaScript (pedigreejs)
│   │       └── data/           # Disease data files
│   └── test/                   # Unit tests
├── build.gradle                # Gradle build configuration
└── README.md
```

## Deploying
To deploy the app, please follow the steps stated below.

**Step 1: Acquiring Files**

Either [clone][clone] or [download][download] the source files.

**Step 2: A Framework**

This app runs on Java (version 11) with some external dependencies depicted below. These can be installed by using the [Gradle][gradle] (version 6.7) framework. Gradle is a Java-based building tool that makes it easy to add functionality through plugins. By defining the following dependencies in Gradle, they will be installed automatically. Please follow the installing of Gradle [here][installing]. In many cases, Gradle comes pre-installed in many IDEs. Selecting it as your preferred framework may be sufficient.

**Step 3: Installing Libraries/Dependencies**

The application requires the installation of the following libraries/dependencies:

- [Java Servlet API][servlet] (version 3.1.0)

The Java Servlet API contains many interfaces and classes that are used by servlets or web container. For example, the web configuration management is processed by this dependency. It is essential for creating a web application in Java.

- [Thymeleaf][thymeleaf] (version 3.0.11)

Thymeleaf is a server-side template engine that is one of the components in charge of producing the user interface.

- [MySQL connector][mysql] (8.0.21)

This dependency is a driver for connecting to a MySQL database server.

- [DButils][dbutils] (version 1.0.2)

Establishes the connection between the database server and the application without the need to store passwords in the code. It reads credentials through a `.my.cnf` file that is located in your home directory.

- [GSON][gson] (version 2.8.6)

A library that is used for converting Java Objects into JSON representation, and vice-versa.

- [JSON][json] (version 20171018)

Just as GSON, JSON is used as a serializer and deserializer for JSON representations.

- [Jackson Databind][jackson] (version 2.2.1)

A general data-binding library for JSON formats. JSON libraries are nonstandardized and some function better in some areas than others.

Gradle makes it quite easy to install new dependencies; this can be achieved by defining them in a `build.gradle` file. It can be done as follows.

```groovy
dependencies {
    implementation 'javax.servlet:javax.servlet-api:4.0.1'
    implementation 'org.thymeleaf:thymeleaf:3.0.15.RELEASE'
    implementation 'mysql:mysql-connector-java:8.0.33'
    implementation 'com.google.code.gson:gson:2.10.1'
    implementation 'org.json:json:20231013'
    implementation 'com.fasterxml.jackson.core:jackson-databind:2.15.3'
}
```

**Step 4: A Web Server**

The running of this application is served by [Tomcat][tomcat] (version 9.0.41). Tomcat implements Java applications to run on local servers and needs to be installed outside of Gradle. After downloading and extracting to a suitable location, test if Tomcat can make a connection by making `bin/*.sh` an executable, running `startup.sh` and directing your browser to `http://localhost:8080/`. If all went well, you should see the management page. For integration in an IDE of your choice, please check the instructions.

**Step 5: Configure Web Settings**

To ensure local storage of uploaded files, the adjustment of some parameters in the `web.xml` is necessary. This file can be found under `./src/main/webapp/WEB-INF`. The parameter value for `upload_dir` and multipart-config location (both are not filled in) need to be pointed to the same directory, or the latter to a temporary directory of choice.

**Step 6: Creating A Database**

To create a functional database, a (local) MySQL server is a necessity. Instructions on setup can be followed [here][mysql-instructions]. Most modern-day Java-based IDEs offer some sort of database integration. For example, one of the most used IDEs, IntelliJ, came up with a tutorial you can follow [here][intellij-instructions]. Next, it is essential to create the tables for database storage; under `.src/main/resources` is a file called `createDatabase.sql`. Execute this file to create all involved tables. After that, make sure a `.my.cnf` file is in the root of your home directory - with all necessary information - to ensure a smooth connection is made. An example of such a file can be seen underneath. 

```console
[client]
user=<db username>
password=<db password>
host=localhost
database=<default database>
```

**Step 7: Run Configuration**

As every IDE has a different method of running configuration, please check instructions. However, the base URL must be pointed to `/home` (`http://localhost:8080/home` (depending on your port number)).

## Usage

If every step was followed successfully, you still need to register for an account to get access to the building environment (under `http://localhost:8080/register`), which is located at `http://localhost:8080/pedigree`.             

## License
The included license covers the code in this repository. See `License`.

## Support
If any issue or question remains, please contact us at [j.c.s.scheper@st.hanze.nl](mailto:j.c.s.scheper@st.hanze.nl) or [m.w.van.der.werff@st.hanze.nl](mailto:m.w.van.der.werff@st.hanze.nl)

[clone]: https://github.com/jscscheper/pedigree-builder.git
[download]: https://github.com/jscscheper/pedigree-builder/archive/refs/heads/main.zip
[gradle]: https://gradle.org/
[installing]: https://gradle.org/install/
[servlet]: https://mvnrepository.com/artifact/javax.servlet/javax.servlet-api
[thymeleaf]: https://mvnrepository.com/artifact/org.thymeleaf/thymeleaf
[mysql]: https://mvnrepository.com/artifact/mysql/mysql-connector-java/5.1.13
[mysql-instructions]: https://dev.mysql.com/doc/
[intellij-instructions]: https://www.jetbrains.com/help/idea/connecting-to-a-database.html
[dbutils]: https://michielnoback.github.io/bincourses/course_contents/webbased1/DButils-1.0.2.jar
[gson]: https://mvnrepository.com/artifact/com.google.code.gson/gson/2.7
[json]: https://mvnrepository.com/artifact/org.json/json
[tomcat]: http://tomcat.apache.org/
[jackson]: https://mvnrepository.com/artifact/com.fasterxml.jackson.core/jackson-databind