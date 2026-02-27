# Digital Diary Note (JavaBasics_Task_192_V0.1)

## 📖 Description
This project demonstrates the modern way to interact with the file system in Java using the `java.nio.file` package. The goal is to create a text file named `note.txt` and write a specific inspirational string to it. This approach is more robust and efficient than the legacy `java.io.File` methods.

## 📋 Requirements Compliance
- **Task**: Create a file named `note.txt`.
- **Content**: Write the string "Today is a great day!" into the file.
- **Tools**: Use `Path` and `Files` classes (Java NIO).
- **Goal**: Master basic file creation and writing operations.

## 🚀 Architectural Stack
- Java 8+ (NIO.2)

## 🏗️ Implementation Details
The program utilizes the `Paths.get()` method to define the file location and `Files.write()` to handle the actual data transfer.
- The string is converted into a byte array because files store binary data.
- The `Files.write()` method is convenient as it automatically handles opening and closing the file stream, reducing the risk of memory leaks.

## 📋 Expected result
A file named `note.txt` appears in the project folder with the following content:
```text
Today is a great day!
```

## 💻 Code Example

Project Structure:

    ├── note.txt
    └── src src/com/yurii/pavlenko/
                            └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Solution {

    public static void main(String[] args) {

        Path notePath = Paths.get("note.txt");
        String dailyNote = "Today is a great day!";

        try {
            Files.write(notePath, dailyNote.getBytes());
            System.out.println("Note successfully saved to note.txt");

            System.out.println("Reading file content...");
            String content = Files.readString(notePath);
            System.out.println("File contains: " + content);

        } catch (IOException e) {

            System.out.println("Error while writing to file: " + e.getMessage());
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
