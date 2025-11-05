# Terminal Usage Guide
## How to Run the Cryptographic Systems Application from Command Line

This guide explains how to compile, run, and use the Java Cryptographic Systems application directly from the terminal/command line.

---

## Prerequisites

Before running the application from terminal, ensure you have:

- **Java 17 or higher** installed
- **Maven 3.6 or higher** installed
- **X11 libraries** (for GUI on Linux systems)

### Check Your Installation

```bash
# Check Java version
java -version

# Check Maven version
mvn -version
```

Expected output should show Java 17+ and Maven 3.6+.

---

## Quick Start

### 1. Navigate to Project Directory

```bash
cd /path/to/cryptographic-systems
```

### 2. Clean and Compile

```bash
mvn clean compile
```

This will:
- Delete old compiled files
- Download dependencies (JavaFX)
- Compile all Java source files

**Expected Output:**
```
[INFO] BUILD SUCCESS
[INFO] Total time: ~10-15 seconds
```

### 3. Run the Application

```bash
mvn javafx:run
```

This will launch the JavaFX GUI application.

**Expected Output:**
```
[INFO] --- javafx-maven-plugin:0.0.8:run (default-cli) @ cryptographic-systems ---
```

Then the GUI window will appear.

---

## Detailed Commands

### Compile Only (Without Running)

```bash
mvn compile
```

### Clean Build Directory

```bash
mvn clean
```

### Package as JAR File

```bash
mvn package
```

This creates a JAR file in `target/cryptographic-systems-1.0.0.jar`

### Run Tests (if you add JUnit tests)

```bash
mvn test
```

### View Dependency Tree

```bash
mvn dependency:tree
```

---

## Alternative: Run Without Maven

If you want to run the compiled classes directly:

### 1. Compile with javac

```bash
javac -d target/classes \
  --module-path /path/to/javafx-sdk/lib \
  --add-modules javafx.controls,javafx.fxml \
  src/main/java/com/crypto/*.java \
  src/main/java/com/crypto/service/*.java \
  src/main/java/com/crypto/ui/*.java
```

### 2. Run with java

```bash
java --module-path /path/to/javafx-sdk/lib \
  --add-modules javafx.controls,javafx.fxml \
  -cp target/classes \
  com.crypto.CryptoApp
```

**Note:** You need to download JavaFX SDK separately for this method.

---

## Using the Application

Once the GUI opens, you have two tabs:

### Tab 1: Symmetric (AES)

**Encrypt:**
```
1. Click "Generate Key" button
2. Type your message in "Input Message"
3. Click "Encrypt"
4. Copy the encrypted output from "Output" area
```

**Decrypt:**
```
1. Paste encrypted text in "Input Message"
2. Make sure the secret key is in "Secret Key" field
3. Click "Decrypt"
4. Original message appears in "Output"
```

### Tab 2: Asymmetric (RSA)

**Encrypt:**
```
1. Click "Generate Key Pair"
2. Type your message (max ~190 characters)
3. Click "Encrypt (Public Key)"
4. Copy encrypted output
```

**Decrypt:**
```
1. Paste encrypted text in "Input Message"
2. Ensure private key is present
3. Click "Decrypt (Private Key)"
4. Original message appears
```

---

## Troubleshooting

### Problem: "mvn: command not found"

**Solution:** Install Maven
```bash
# On Ubuntu/Debian
sudo apt-get install maven

# On macOS with Homebrew
brew install maven

# On Windows
# Download from https://maven.apache.org/download.cgi
```

### Problem: "java: command not found"

**Solution:** Install Java 17+
```bash
# On Ubuntu/Debian
sudo apt-get install openjdk-17-jdk

# On macOS with Homebrew
brew install openjdk@17

# On Windows
# Download from https://adoptium.net/
```

### Problem: GUI doesn't appear / X11 errors

**Solution:** Install X11 libraries (Linux)
```bash
sudo apt-get install libxrender1 libxtst6 libxi6
```

**For headless systems:** You cannot run JavaFX GUI without a display server.

### Problem: "Could not find or load main class"

**Solution:** Rebuild the project
```bash
mvn clean compile
mvn javafx:run
```

### Problem: JavaFX libraries not found

**Solution:** Maven handles this automatically. If issues persist:
```bash
mvn dependency:resolve
mvn clean install
```

---

## Advanced: Running in Headless Mode (No GUI)

If you want to use the cryptographic functions without GUI (for testing):

### Create a Test Class

Create `src/main/java/com/crypto/TestCrypto.java`:

```java
package com.crypto;

import com.crypto.service.*;
import javax.crypto.SecretKey;
import java.security.KeyPair;

public class TestCrypto {
    public static void main(String[] args) throws Exception {
        // Test AES
        System.out.println("=== Testing AES ===");
        SecretKey key = SymmetricEncryption.generateKey();
        String plaintext = "Hello AES!";
        String encrypted = SymmetricEncryption.encrypt(plaintext, key);
        String decrypted = SymmetricEncryption.decrypt(encrypted, key);
        
        System.out.println("Original: " + plaintext);
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
        
        // Test RSA
        System.out.println("\n=== Testing RSA ===");
        KeyPair keyPair = AsymmetricEncryption.generateKeyPair();
        String rsaPlaintext = "Hello RSA!";
        String rsaEncrypted = AsymmetricEncryption.encrypt(rsaPlaintext, keyPair.getPublic());
        String rsaDecrypted = AsymmetricEncryption.decrypt(rsaEncrypted, keyPair.getPrivate());
        
        System.out.println("Original: " + rsaPlaintext);
        System.out.println("Encrypted: " + rsaEncrypted);
        System.out.println("Decrypted: " + rsaDecrypted);
    }
}
```

### Compile and Run

```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.crypto.TestCrypto"
```

---

## Environment Variables

You can set these environment variables for customization:

```bash
# Set Java heap size
export MAVEN_OPTS="-Xmx1024m"

# Set specific Java version (if multiple installed)
export JAVA_HOME=/path/to/java17
```

---

## Build Information

**Project Structure:**
```
cryptographic-systems/
├── pom.xml                    # Maven configuration
├── src/
│   └── main/
│       └── java/
│           └── com/crypto/
│               ├── CryptoApp.java
│               ├── service/
│               │   ├── SymmetricEncryption.java
│               │   └── AsymmetricEncryption.java
│               └── ui/
│                   ├── SymmetricPanel.java
│                   └── AsymmetricPanel.java
└── target/                    # Compiled files (auto-generated)
```

**Dependencies (auto-downloaded by Maven):**
- JavaFX Controls 21.0.1
- JavaFX FXML 21.0.1
- Java Cryptography Extension (built-in)

---

## Performance Tips

### Faster Compilation

```bash
# Skip tests (if any)
mvn clean compile -DskipTests

# Use multiple threads
mvn -T 4 clean compile
```

### Offline Mode (if dependencies already downloaded)

```bash
mvn -o javafx:run
```

---

## Common Workflows

### Development Workflow

```bash
# 1. Make code changes
# 2. Compile and run
mvn clean javafx:run

# 3. If it works, commit changes
git add .
git commit -m "Your message"
```

### Testing Workflow

```bash
# Compile
mvn compile

# Run with test data
mvn exec:java -Dexec.mainClass="com.crypto.TestCrypto"

# Check for compilation errors
mvn validate
```

### Deployment Workflow

```bash
# Create distribution package
mvn clean package

# JAR file will be in target/
ls -lh target/cryptographic-systems-1.0.0.jar
```

---

## Exit the Application

- **From GUI:** Click the window close button (X)
- **From Terminal:** Press `Ctrl+C` if running in foreground

---

## Getting Help

### Maven Help

```bash
# List available goals
mvn help:describe -Dplugin=javafx

# Show effective POM
mvn help:effective-pom
```

### Java Help

```bash
# List available modules
java --list-modules | grep javafx
```

---

## Quick Reference Card

| Task | Command |
|------|---------|
| Compile | `mvn compile` |
| Run GUI | `mvn javafx:run` |
| Clean | `mvn clean` |
| Package JAR | `mvn package` |
| Run tests | `mvn test` |
| Check dependencies | `mvn dependency:tree` |
| Full rebuild | `mvn clean install` |

---

**Tip:** Add an alias to your `.bashrc` or `.zshrc` for quick access:

```bash
alias crypto-run='cd /path/to/project && mvn javafx:run'
```

Then just type `crypto-run` from anywhere!

---

**End of Terminal Usage Guide**
