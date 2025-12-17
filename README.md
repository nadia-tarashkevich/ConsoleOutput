# ConsoleOutput

Plain Java console app that types 9 lines with a rotating spinner.

## Run from command line (no build tool)

From the project root:

1) Compile
```
mkdir -p out
javac -d out src/Main.java
```

2) Run
```
java -cp out Main
```

Optional: Create a runnable JAR
```
jar --create --file console-output.jar --main-class Main -C out .
java -jar console-output.jar
```
