package com.example.time.app;

import com.example.time.TimeToWordsConverter;
import com.example.time.TimeToWordsConverterFactory;
import com.example.time.util.TimeInputParser;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main entry point for the British Time Spoken Converter application.
 */
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            TimeToWordsConverter converter = TimeToWordsConverterFactory.create();

            System.out.print("Enter time in HH:mm format: ");
            String input = scanner.nextLine();

            try {
                int[] timeParts = TimeInputParser.parse(input);
                int hour = timeParts[0];
                int minute = timeParts[1];

                String spokenForm = converter.convert(hour, minute);
                System.out.println("Spoken form: " + spokenForm);
            } catch (IllegalArgumentException e) {
                LOGGER.log(Level.WARNING, "Invalid input: {0}", e.getMessage());
                System.out.println(e.getMessage());
            }
        }
    }
}

