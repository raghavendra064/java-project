# QR Code Generator

A simple Java-based **QR Code Generator** that converts text or URLs into QR codes. The application uses the **ZXing (Zebra Crossing)** external library to generate QR codes and provides an option to save the generated QR code as a PNG image.

## Features

- Generate QR codes from text
- Generate QR codes from URLs
- Input validation
- Display generated QR code
- Save QR code as PNG image
- Simple graphical user interface using Java Swing
- Uses the ZXing external library
- Error handling for invalid input and file operations

## Technologies Used

- **Java**
- **Java Swing** – Graphical User Interface
- **ZXing (Zebra Crossing)** – QR code generation
- **VS Code** – Development environment

## Project Structure

```text
QR-Code-Generator/
│
├── lib/
│   ├── core-3.5.3.jar
│   └── javase-3.5.3.jar
│
├── QRCodeGenerator.java
├── QRCodeGenerator.class
└── README.md
```

> `QRCodeGenerator.class` is generated automatically after compiling the Java program. It does not need to be manually created.

## Requirements

Before running the project, install:

1. Java JDK
2. Visual Studio Code
3. VS Code Extension Pack for Java
4. ZXing library JAR files

Check Java installation using:

```bash
java -version
javac -version
```

Both commands should display the installed Java version.

## ZXing Library

This project uses the ZXing library for QR code generation.

Required JAR files:

```text
core-3.5.3.jar
javase-3.5.3.jar
```

Place both JAR files inside the `lib` folder.

ZXing GitHub:

https://github.com/zxing/zxing

## How to Run

### 1. Clone or Download the Project

Download or clone this project to your computer.

Open the project folder in VS Code.

### 2. Open Terminal

In VS Code, open:

```text
Terminal → New Terminal
```

Make sure the terminal is inside the project directory.

### 3. Compile the Program

Run:

```powershell
javac -cp "lib/*" QRCodeGenerator.java
```

If there are no errors, the Java program has been compiled successfully.

### 4. Run the Program

Run:

```powershell
java -cp ".;lib/*" QRCodeGenerator
```

The QR Code Generator application will open.

## How to Use

### Step 1

Enter any text or URL in the input box.

Example:

```text
Hello World
```

### Step 2

Click:

```text
Generate QR Code
```

The application will generate and display the QR code.

### Step 3

Click:

```text
Save QR Code
```

Choose the location where you want to save the QR code.

The QR code will be saved as a PNG image.

## Example

Input:

```text
https://www.google.com
```

Output:

```text
Generated QR Code
```

After scanning the QR code with a smartphone, it can open the specified URL.

## Input Validation

The application checks whether the input field is empty.

If the user clicks **Generate QR Code** without entering any text or URL, the application displays an error message:

```text
Please enter some text or a URL.
```

## Working Flow

```text
User enters Text / URL
          ↓
    Input Validation
          ↓
     QRCodeWriter
          ↓
      ZXing Library
          ↓
    Generate QR Code
          ↓
    Display QR Code
          ↓
      Save as PNG
```

## Main Components

### Java Swing

Java Swing is used to create the graphical user interface, including:

- Text field
- Buttons
- Labels
- Dialog boxes
- File chooser

### ZXing

ZXing is an open-source barcode processing library. It is used in this project to create the QR code from the entered text or URL.

### File Handling

Java file handling is used to save the generated QR code as a PNG image.

## Error Handling

The application handles:

- Empty input
- QR code generation errors
- File saving errors
- Invalid file operations

## Future Enhancements

The project can be improved by adding:

- QR code size selection
- Different QR code colors
- Logo insertion
- QR code history
- QR code scanner
- Dark/light themes
- Support for Wi-Fi QR codes
- Support for contact/vCard QR codes

## Author

**Mallikarjun Yadahalli**

Java Mini Project – QR Code Generator