# Easy Quote test automation
## Tools

- **Java** -  Programming language for Test Automaton Framework (TAF) API implementation and test logic implementation
- **[Cucumber](http://meta.math.stackexchange.com/questions/5020/mathjax-basic-tutorial-and-quick-reference)** - Tool for BDD tests definition using Gherkin annotation
- **[Selenide](https://selenide.org/)** - Selenium-based framework for UI based test automation in browser
- **[Allure Report](https://docs.qameta.io/allure/)** - Powerful reporting framework for represent test execution results

## Structure
PROJECT STRUCTURE

    <Project_root>
        ├── at-/ - Automated testing project
             ├── at-eq-rest/ - Submodule for automated tests via REST-api
             │        ├── build.gradle  - REST submodule build file 
             │        ├── src/      - 
             │        │     ├── main/
             │        │     ├── test/
             │        │     │    ├── java/
             │        │     │    │      ├── com.amag.easyquote.at/
             │        │     │    │             ├── api/
             │        │     │    │             │     ├── entities/ - Common test entities for EasyQute
             │        │     │    │             │     ├── steps/  - Common REST-based test steps
             │        │     │    │             └── utils/ - Utility classes for work with files/strings/properties/...
             │        │     │    └── resources/
             │        │     │          ├── config.properties - Config-file with static test data (test URL, default user, ...)
             │        │     │          ├── features/api/ - Storage of Cucumber featire-files (tests defintions) for REST API module
             │       ...   ...        ...
             ├── at-eq-ui/ - Submodule for automated tests via UI in browser
             |       ├── build.gradle -UI submodule build file 
             │       ├── src/
             │       │     ├── main/
             │       │     ├── test/
             │       │     │     ├── java/
             │       │     │     │      └── com.amag.easyquote.at.ui/
             │       │     │     │              ├── modules/ - Modules to operate with UI panels/dialogs.
             │       │     │     │              ├── pages/ -  Page objects to operate with browser UI 
             │       │     │     │              ├── steps/ -  UI-based test steps definitions
             │       │     │     └── resources/
             │       │     │          ├── config.properties - Config-file with static test data (test URL, default user, ...)
             │       │     │          ├── features/ui/  - Storage of Cucumber feature-files (tests defintions) for UI module
             │      ...   ...        ...
             ├── build.gradle - Gradle build file for parent project
             ├── gradle/     - Portable Gradle
             ├── gradlew     - Gradle runner script for Linux/Mac platforms
             ├── gradlew.bat - Gradle runner script for Windows platform
             ├── runtests.bat - Tests runner bat-script for Winows
             ├── runtests.sh - Tests runner shell-script for Linux/Mac
             └── settings.gradle   - Root Gradle config-file

## EXECUTION
Preconditions:
- JDK  1.8 + should be installed on dev machine
- Google Chrome browser should be installed on dev machine

Steps:
  
1. Check out project sources from GitHub
2. Open terminal/shell and navigate to just checked out sources folder
3. Change dir to **at/**  subfolder 
4. Run **runtests.bat** (for Windows) or **./runtests.sh** (for Linux/Mac) script. Note: on Linux-based systems make sure that **gradlew** and **runtests.sh** scripts are executable (do `chmod 777 gradlew runtests.sh` )
5. Wait until test execution is finished. By default test report should be brought up in defaul system browser after test execution is completed 

## IDE Configuration
### Eclipse
   1. Eclipse IDE for Java Developers is installed. **Cucumber Eclipse** plugin is installed.
   2. Open "File"->"Import" menu item
   3. Pick "Gradle"->"Existing Gradle Project" item on "Import" dialog 
   4. On "Import Gradle Project" dialog point "Project root directory" to absolute path of checked out **at/** folder from qa project root on your local filesystem. Next->Next->Finish.
   5.  Wait until project is imported and all dependencies are resolved.
   6. In package explorer navigate to **/at-eq-ui/src/test/resources/features/ui/asset.feature**.
   7. In code editor do right click on any scenario name and from context menu run item **Run As-> Cucumber Feature**