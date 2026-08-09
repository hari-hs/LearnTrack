# Setup Instructions

## JDK version used

This project targets JDK 17 or newer and was built and tested with the version below.
Paste the output of `java -version` here once it's confirmed:

```
[PASTE java -version OUTPUT HERE]
```

## Installing the JDK

### Windows

1. Download the JDK installer (17 or newer) from Oracle or Adoptium (Eclipse Temurin).
2. Run the installer and accept the default install location.
3. Add the JDK's `bin` folder to your `PATH` if the installer didn't do it automatically:
   Settings → System → About → Advanced system settings → Environment Variables → edit
   `Path` → add something like `C:\Program Files\Java\jdk-17\bin`.
4. Open a new PowerShell window and run `java -version` and `javac -version` to confirm
   both are found.

### macOS

1. Install via Homebrew: `brew install openjdk@17`.
2. Homebrew prints a command to link it onto your `PATH` — run that, or add it manually
   to your shell profile (`~/.zshrc` for the default zsh shell).
3. Open a new terminal and run `java -version` and `javac -version` to confirm.

### Linux

1. Debian/Ubuntu: `sudo apt update && sudo apt install openjdk-17-jdk`.
2. Fedora: `sudo dnf install java-17-openjdk-devel`.
3. Run `java -version` and `javac -version` to confirm the install.

## Hello World

Save this as `HelloWorld.java` in an empty scratch folder (not inside this project):

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile it, then run it:

```
javac HelloWorld.java
java HelloWorld
```

`javac` reads `HelloWorld.java` and produces `HelloWorld.class` (bytecode). `java` then
loads that `.class` file and runs it, printing `Hello, World!` to the console.

**[SCREENSHOT: paste a screenshot here of the terminal running the two commands above and
showing the "Hello, World!" output]**

## Compiling and running LearnTrack

Run these from the project root (the folder containing `src/`).

### bash (macOS/Linux)

```bash
find src -name "*.java" | xargs javac -d out
java -cp out com.airtribe.learntrack.Main
```

### PowerShell (Windows)

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java -Path src).FullName
java -cp out com.airtribe.learntrack.Main
```

Both commands compile every `.java` file under `src/` into an `out/` folder (created
automatically), then run the program's entry point, `Main.main()`.

## Running from VS Code

1. Install the **Extension Pack for Java** (Microsoft) from the Extensions panel.
2. Open the `LearnTrack` project folder in VS Code (File → Open Folder).
3. Open `src/com/airtribe/learntrack/Main.java`.
4. Click the **Run** link that appears above `public static void main(String[] args)`,
   or right-click anywhere in the file and choose **Run Java**.
5. VS Code compiles the project in the background and opens an integrated terminal
   showing the program's console output, where you can type input as normal.
