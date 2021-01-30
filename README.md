# Pedigree Tracker Web Application
[intro]

## Deploying
To deploy the app, please follow the steps stated below.

**Step 1: Acquiring Files**

Either [clone][clone] or [download][download] the source files.

**Step 2: A Framework**

This app runs on Java (version 11) with some external dependencies depicted below. These can be installed by using the [Gradle][gradle] (version 6.7) framework. Gradle is a Java-based building tool that makes it easy to add functionality through plugins. By defining the following dependencies in Gradle, they will be installed automatically. Please follow the installing of Gradle [here][installing]. In many cases, Gradle comes pre-installed in many IDEs. Selecting it as your preffered framework may be sufficient.

**Step 3: Installing Libraries/Dependencies**

The application requires the installation of the following libraries/dependencies:

- Java Servlet API (version 3.1.0)

- Thymeleaf (version 3.0.11)

- MySQL connector (8.0.21)

- DButils (version 1.0.2)

- GSON (version 2.8.6)

- JSON (version 20171018)

Gradle makes it quite easy to install new dependencies; this can be achieved by defining them in a `build.gradle` file. It can be done as follows.

```java
dependencies {
  // Servlets
  implementation 'javax.servlet:javax.servlet-api:3.1.0'
  // Thymeleaf
  implementation 'org.thymeleaf:thymeleaf:3.0.11.RELEASE'
  // MySQL
  implementation 'mysql:mysql-connector-java:8.0.21'
  // DButils (local)
  compile files('<path-to-your-cnf-file>')
  // JSON
  implementation 'com.google.code.gson:gson:2.8.6'
  implementation 'org.json:json:20171018'
}
```

**Step 4: A Webserver**


**Step 5: Configure Web Settings**

## Usage

## License
The included license covers the code in this repository. See `License`.

## Support
If any issue or question remains, please contact us at [d.j.scheper@st.hanze.nl](mailto:d.j.scheper@st.hanze.nl) or [m.w.van.der.werff@st.hanze.nl](mailto:m.w.van.der.werff@st.hanze.nl)

[clone]: https://djscheper@bitbucket.org/djscheper/thema10.git
[download]: https://bitbucket.org/djscheper/thema10/src/master/
[gradle]: https://gradle.org/
[installing]: https://gradle.org/install/
[intellij]: https://www.jetbrains.com/idea/
[example]: https://bitbucket.org/djscheper/javawrapper/raw/68768c44a0bfce3b8c5030cc9b7f265144344a5c/build/libs/data/test_arff_withlog.arff
