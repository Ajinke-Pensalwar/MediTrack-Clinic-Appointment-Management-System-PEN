# Setup Instructions

## Environment Setup

1. Install JDK 17 or later.
2. Set `JAVA_HOME` to the JDK installation directory.
3. Add `%JAVA_HOME%\bin` to your system `PATH`.

## Build and Run

From the project root:

```powershell
javac -d out src\main\java\com\airtribe\meditrack\*.java src\main\java\com\airtribe\meditrack\entity\*.java src\main\java\com\airtribe\meditrack\service\*.java src\main\java\com\airtribe\meditrack\util\*.java src\main\java\com\airtribe\meditrack\exception\*.java src\main\java\com\airtribe\meditrack\interfaces\*.java src\main\java\com\airtribe\meditrack\test\*.java
java -cp out com.airtribe.meditrack.Main
```

## Optional Data Load

Run with `--loadData` to load saved patients and doctors from CSV.

```powershell
java -cp out com.airtribe.meditrack.Main --loadData
```
