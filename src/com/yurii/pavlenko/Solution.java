package com.yurii.pavlenko;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Digital diary simulation demonstrating file writing with Java NIO.
 */
public class Solution {

    public static void main(String[] args) {
        // Define the path to the file
        Path notePath = Paths.get("note.txt");

        // Prepare the data to be written
        String dailyNote = "Today is a great day!";

        try {
            // Write the string to the file (converted to bytes)
            Files.write(notePath, dailyNote.getBytes());
            System.out.println("Note successfully saved to note.txt");

            // Reading and verifying the content
            System.out.println("Reading file content...");
            String content = Files.readString(notePath);
            System.out.println("File contains: " + content);

        } catch (IOException e) {
            // Error handling for cases like "access denied" or "disk full"
            System.out.println("Error while writing to file: " + e.getMessage());
        }
    }
}