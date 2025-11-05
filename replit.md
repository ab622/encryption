# Java Cryptographic Systems Project

## Project Information

**Title**: Java Cryptographic Systems Implementation
**Purpose**: Educational cryptography application demonstrating AES and RSA encryption
**Created**: November 2025
**Technology Stack**: Java 17, JavaFX 21, Maven

## Project Architecture

### Core Components

1. **CryptoApp.java** - Main application class
   - Entry point for JavaFX application
   - Creates tabbed interface for symmetric and asymmetric modes

2. **Service Layer** (com.crypto.service)
   - `SymmetricEncryption.java` - AES-128 CBC implementation
   - `AsymmetricEncryption.java` - RSA-2048 implementation

3. **UI Layer** (com.crypto.ui)
   - `SymmetricPanel.java` - GUI for AES operations
   - `AsymmetricPanel.java` - GUI for RSA operations

### Dependencies

- JavaFX Controls (21.0.1)
- JavaFX FXML (21.0.1)
- Java Cryptography Extension (built-in)
- X11 libraries (for GUI rendering)

## Recent Changes

### November 5, 2025
- Initial project setup with Maven structure
- Implemented AES-128 symmetric encryption with CBC mode
- Implemented RSA-2048 asymmetric encryption
- Created JavaFX GUI with tabbed interface
- Installed required X11 system libraries
- Configured VNC workflow for desktop application
- Created comprehensive documentation

## Development Notes

### Running the Application

The application runs as a desktop GUI application in VNC mode:
```bash
mvn clean javafx:run
```

### Key Implementation Details

- **AES**: Uses CBC mode with random IV prepended to ciphertext
- **RSA**: 2048-bit keys for strong security
- **Encoding**: All output uses Base64 for readability
- **Error Handling**: User-friendly alerts for all error conditions

### System Requirements

- Java 17+ (GraalVM 22.3 installed)
- Maven 3.6+
- X11 libraries (installed: libXxf86vm, libXtst, libX11, etc.)

## Assignment Requirements

This project fulfills all requirements:
- ✅ Symmetric encryption (AES)
- ✅ Asymmetric encryption (RSA)
- ✅ User-friendly GUI (JavaFX)
- ✅ Key generation capabilities
- ✅ Comprehensive documentation
- ✅ Security considerations
- ✅ Testing scenarios

## User Preferences

_No specific user preferences recorded yet._
