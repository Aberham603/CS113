import java.io.*;
import java.util.Scanner;
import java.nio.file.Files;
import java.util.Arrays;

/**
 * MyProgram.java
 *
 * ------------------------------------------------------------
 * DRIVER PROGRAM FOR HUFFMAN COMPRESSION SYSTEM
 * ------------------------------------------------------------
 *
 * This program demonstrates the full compression pipeline:
 *
 * 1. Download text from a website
 * 2. Clean and store it as a file (original.txt)
 * 3. Build a Huffman Tree from the file
 * 4. Encode the file into binary (encoded.txt)
 * 5. Decode the binary back into text (decoded.txt)
 * 6. Compare file sizes and compute compression %
 *
 * ------------------------------------------------------------
 * STUDENT OBJECTIVES
 * ------------------------------------------------------------
 * You must complete the missing driver logic for:
 *
 * - file creation workflow
 * - encoding pipeline
 * - decoding pipeline
 * - file reading/writing helpers
 * - bit counting logic
 *
 * ------------------------------------------------------------
 * IMPORTANT CONCEPTS
 * ------------------------------------------------------------
 * This program connects multiple concepts:
 *
 * - File I/O (reading/writing files)
 * - Huffman Trees (compression)
 * - Strings and binary encoding
 * - Compression analysis
 *
 * ------------------------------------------------------------
 * OUTPUT FILES
 * ------------------------------------------------------------
 * original.txt → cleaned website text
 * encoded.txt  → Huffman binary string
 * decoded.txt  → reconstructed original text
 *
 */
public class MyProgram {

    /*
     * =========================================================
     * FILE NAMES USED IN PROGRAM
     * =========================================================
     *
     * These constants define the filenames used throughout
     * the compression process.
     *
     * DO NOT change these unless instructed.
     */

    // TODO:
    // Create 3 constant String variables:
    //
    // 1. ORIGINAL_FILE
    //    - name of cleaned text file from website
    //
    public static final String ORIGINAL_FILE = "original.txt";
    // 2. ENCODED_FILE
    //    - name of compressed binary file
    public static final String ENCODED_FILE = "encoded.txt";
    // 3. DECODED_FILE
    //    - name of reconstructed text file
    public static final String DECODED_FILE = "decode.txt";



    // =========================================================
    // MAIN METHOD
    // =========================================================

    /**
     * Main driver method that executes the full Huffman
     * compression pipeline.
     *
     * STEP-BY-STEP WORKFLOW:
     *
     * --------------------------------------------------------
     * STEP 1: DECLARE VARIABLES
     * --------------------------------------------------------
     * You will need variables for:
     * - user input (Scanner)
     * - URL string
     * - original file contents
     * - encoded binary string
     * - decoded string
     * - HuffmanTree object
     *
     * --------------------------------------------------------
     * STEP 2: GET USER INPUT
     * --------------------------------------------------------
     * Ask the user for a URL to download text from.
     *
     * --------------------------------------------------------
     * STEP 3: CREATE ORIGINAL FILE
     * --------------------------------------------------------
     * Call helper method to download and clean website text.
     *
     * --------------------------------------------------------
     * STEP 4: BUILD HUFFMAN TREE
     * --------------------------------------------------------
     * Read original file and construct HuffmanTree.
     *
     * --------------------------------------------------------
     * STEP 5: ENCODE FILE
     * --------------------------------------------------------
     * Convert original text into binary string.
     *
     * --------------------------------------------------------
     * STEP 6: SAVE ENCODED FILE
     * --------------------------------------------------------
     * Write binary string to encoded.txt.
     *
     * --------------------------------------------------------
     * STEP 7: READ ENCODED FILE
     * --------------------------------------------------------
     * Load encoded binary back into memory.
     *
     * --------------------------------------------------------
     * STEP 8: DECODE FILE
     * --------------------------------------------------------
     * Convert binary string back into original text.
     *
     * --------------------------------------------------------
     * STEP 9: SAVE DECODED FILE
     * --------------------------------------------------------
     * Write decoded text to decoded.txt.
     *
     * --------------------------------------------------------
     * STEP 10: COMPRESSION ANALYSIS
     * --------------------------------------------------------
     * Compute:
     * - original bits (assume 8 bits per character)
     * - encoded bits (count of 0s and 1s)
     * - compression percentage
     *
     */
    public static void main(String[] args) {

        // =====================================================
        // TODO STEP 1: DECLARE VARIABLES
        // =====================================================
        //
        // Create variables for:
        //
        // - Scanner keyboard
        // - String url
        // - String originalMessage
        // - String encodedMessage
        // - String decodedMessage
        // - HuffmanTree huffmanTree
        //
        // These variables will be used throughout the program.
        Scanner keyboard;
        String url, originalMessage, encodedMessage, decodedMessage;
        HuffmanTree huffmanTree;


        // =====================================================
        // TODO STEP 2: INITIALIZE SCANNER
        // =====================================================
        //
        // Create a Scanner object for keyboard input.
        keyboard = new Scanner(System.in);


        // =====================================================
        // TODO STEP 3: GET WEBSITE URL
        // =====================================================
        //
        // Prompt the user:
        // "Enter website URL: "
        //
        // Read the URL from keyboard input.
        System.out.print("Enter website URL: ");
        url = keyboard.nextLine();
        
        // =====================================================
        // TODO STEP 4: CREATE ORIGINAL FILE
        // =====================================================
        //
        // Call:
        // createOriginalFile(url, ORIGINAL_FILE)
        //
        // This will:
        // - download website text
        // - clean it
        // - store it in original.txt
        createOriginalFile(url, ORIGINAL_FILE);


        // =====================================================
        // TODO STEP 5: READ ORIGINAL FILE
        // =====================================================
        //
        // Use readFile(ORIGINAL_FILE)
        // Store result in originalMessage
        originalMessage = readFile(ORIGINAL_FILE);


        // =====================================================
        // TODO STEP 6: BUILD HUFFMAN TREE
        // =====================================================
        //
        // Create a new HuffmanTree using:
        // originalMessage
        //
        // Store it in huffmanTree
        huffmanTree = new HuffmanTree(originalMessage);


        // =====================================================
        // TODO STEP 7: ENCODE MESSAGE
        // =====================================================
        //
        // Call:
        // huffmanTree.encode(originalMessage)
        //
        // Store result in encodedMessage
        encodedMessage = huffmanTree.encode(originalMessage);


        // =====================================================
        // TODO STEP 8: WRITE ENCODED FILE
        // =====================================================
        //
        // Call createFile(ENCODED_FILE, encodedMessage)
        createFile(ENCODED_FILE, encodedMessage);


        // =====================================================
        // TODO STEP 9: READ ENCODED FILE
        // =====================================================
        //
        // Re-read encoded file using:
        // readFile(ENCODED_FILE)
        //
        // Store result back into encodedMessage
        encodedMessage = readFile(ENCODED_FILE);


        // =====================================================
        // TODO STEP 10: DECODE MESSAGE
        // =====================================================
        //
        // Call:
        // huffmanTree.decode(encodedMessage)
        //
        // Store result in decodedMessage
        decodedMessage = huffmanTree.decode(encodedMessage);


        // =====================================================
        // TODO STEP 11: WRITE DECODED FILE
        // =====================================================
        //
        // Call createFile(DECODED_FILE, decodedMessage)
        createFile(DECODED_FILE, decodedMessage);


        // =====================================================
        // TODO STEP 12: COMPUTE COMPRESSION STATISTICS
        // =====================================================
        //
        // ORIGINAL BITS:
        // - use TextFileGenerator.getNumChars(original file)
        // - multiply by 8 (ASCII assumption)
        //
        // ENCODED BITS:
        // - use countBits(encoded file)
        //
        // COMPRESSION PERCENT:
        // ((original - encoded) / original) * 100
        int originalBits = TextFileGenerator.getNumChars(ORIGINAL_FILE) * 8;
        int encodedBits = countBits(ENCODED_FILE);
        double compressionPercent = (((double) originalBits - encodedBits) / originalBits) * 100;


        // =====================================================
        // TODO STEP 13: DISPLAY RESULTS
        // =====================================================
        //
        // Print:
        // - originalBits
        // - encodedBits
        // - compression percentage formatted to 2 decimals
        System.out.println("Original Bits Total: " + originalBits);
        System.out.println("Encoded Bits Total: " + encodedBits);
        System.out.println("Compression Percentage: " + compressionPercent);
        
        // I added these lines to make sure the code worked.
        // System.out.println("\n=== ORIGINAL FILE ===");
        // System.out.println(readFile(ORIGINAL_FILE));
        
        // System.out.println("\n=== ENCODED FILE ===");
        // System.out.println(readFile(ENCODED_FILE));
        
        // System.out.println("\n=== DECODED FILE ===");
        // System.out.println(readFile(DECODED_FILE));


        // =====================================================
        // TODO STEP 14: CLOSE SCANNER
        // =====================================================
        //
        // Close keyboard scanner to prevent resource leak.
        keyboard.close();

    }



    // =========================================================
    // CREATE ORIGINAL FILE
    // =========================================================

    /**
     * Downloads website text, cleans it, and saves it to a file.
     *
     * STUDENT TASK:
     * - Call TextFileGenerator.makeCleanFile(...)
     * - Handle IOException properly
     */
    public static void createOriginalFile(String url,
                                         String outputFileName) {

        // TODO:
        // Use TextFileGenerator.makeCleanFile(url, outputFileName)
        //
        // Wrap in try-catch block:
        // catch IOException
        // Print error message if failure occurs
        try
        {
            TextFileGenerator.makeCleanFile(url, outputFileName);
        }
        catch(IOException e)
        {
            System.out.println("Error trying to create a clean original file.");
        }



    }



    // =========================================================
    // CREATE FILE
    // =========================================================

    /**
     * Writes a string into a file.
     *
     * STUDENT TASK:
     * - Open PrintWriter
     * - Write contents
     * - Close file
     * - Handle IOException
     */
    public static void createFile(String fileName, String contents) {

        // TODO:
        // 1. Create PrintWriter using FileWriter
        // 2. Write contents using print()
        // 3. Close file
        // 4. Use try-catch for IOException
        try
        {
            FileWriter file = new FileWriter(fileName);
            PrintWriter writer = new PrintWriter(file);
            writer.print(contents);
            writer.close();
            file.close();
        }
        catch(IOException e)
        {
            System.out.println("There was an error trying to write onto the file.");
        }
        
        
    }



    // =========================================================
    // READ FILE
    // =========================================================

    /**
     * Reads an entire file into a single String.
     *
     * STUDENT TASK:
     * - Use Scanner(File)
     * - Append each line into StringBuilder
     * - Preserve newlines
     */
    public static String readFile(String fileName) {

        // TODO:
        // 1. Create StringBuilder fileContents
        // 2. Open Scanner with File(fileName)
        // 3. Loop while hasNextLine()
        // 4. Append line + newline if needed
        // 5. Close scanner
        // 6. Handle FileNotFoundException
        StringBuilder fileContents = new StringBuilder();
        
        try
        {
            Scanner reader = new Scanner(new File(fileName));
            
            while(reader.hasNextLine())
            {
                fileContents.append(reader.nextLine());
            }
            
            reader.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println(fileName + " could not be read.");
        }
        
        
        return fileContents.toString(); 
    }



    // =========================================================
    // COUNT BITS
    // =========================================================

    /**
     * Counts number of bits in a binary string file.
     *
     * STUDENT TASK:
     * - Read file as string
     * - Return length of string
     */
    public static int countBits(String fileName) {

        // TODO:
        // 1. Read file using readFile(fileName)
        // 2. Return length of resulting string
        //
        // NOTE:
        // encoded file contains only '0' and '1'
        // so length = number of bits



        return readFile(fileName).length();
    }

}
