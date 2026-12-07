import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Arrays;

/**
 * HuffmanTree.java
 *
 * This class is responsible for:
 * 1. Building a Huffman Tree from a message
 * 2. Encoding messages into binary strings
 * 3. Decoding binary strings back into text
 *
 * ------------------------------------------------------------
 * OVERVIEW OF HUFFMAN CODING
 * ------------------------------------------------------------
 * Huffman Coding is a compression algorithm that:
 *
 * - Counts how often each character appears
 * - Builds a binary tree using frequencies
 * - Gives shorter binary codes to common characters
 * - Gives longer binary codes to rare characters
 *
 * Example:
 * Character Frequencies:
 * A = 10
 * B = 2
 * C = 1
 *
 * Possible Huffman Codes:
 * A = 0
 * B = 10
 * C = 11
 *
 * The encoded message becomes much smaller than standard ASCII.
 *
 * ------------------------------------------------------------
 * IMPORTANT DATA STRUCTURES USED
 * ------------------------------------------------------------
 * BinaryTree<HuffData>
 *      Represents the Huffman Tree.
 *
 * PriorityQueue
 *      Always removes the smallest-frequency tree first.
 *
 * ArrayList<FrequencyTable>
 *      Stores character -> binary code mappings.
 *
 * ------------------------------------------------------------
 * STUDENT OBJECTIVES
 * ------------------------------------------------------------
 * You must complete:
 *
 * 1. Constructor
 * 2. encode()
 * 3. decode()
 * 4. buildTree()
 * 5. createSymbols()
 * 6. buildFrequencyTable()
 * 7. HuffData class
 * 8. CompareHuffmanTrees.compare()
 * 9. FrequencyTable class
 *
 * ------------------------------------------------------------
 * HELPFUL HINT
 * ------------------------------------------------------------
 * Draw small Huffman trees by hand before coding.
 * Understanding the tree visually makes the recursion MUCH easier.
 */

public class HuffmanTree implements HuffmanInterface {

    // =========================================================
    // INSTANCE VARIABLES
    // =========================================================

    /**
     * The completed Huffman tree used for encoding and decoding.
     *
     * This tree will be built from the frequencies of characters
     * found in the original message.
     */
    // TODO:
    // Create a BinaryTree<HuffData> variable named huffTree.
    //
    // This variable should store the completed Huffman tree.
    private BinaryTree<HuffData> huffTree;



    /**
     * Table used to store:
     * Character -> Huffman binary code
     *
     * Example:
     * A -> 0
     * B -> 10
     * C -> 11
     *
     * This table makes encoding MUCH faster because we do not
     * need to search the tree every time we encode a character.
     */
    // TODO:
    // Create an ArrayList of FrequencyTable objects.
    //
    // Name it dataTable.
    ArrayList<FrequencyTable> dataTable;


    /**
     * Array of all valid characters allowed in messages.
     *
     * We only count frequencies for characters found here.
     *
     * Includes:
     * - lowercase letters
     * - uppercase letters
     * - digits
     * - whitespace
     * - punctuation
     */
    // TODO:
    // Copy the complete Character array from the assignment instructions
    // or lecture notes.
    //
    // IMPORTANT:
    // The order matters because indexes are used for counting frequencies.
    //
    // Suggested variable name:
    // validCharacters
    //
    // Suggested type:
    // private Character[] validCharacters = { ... };
    private Character[] validCharacters = {' ', 'e', 't', 'a','o','i','n','s','r','h','d','l','u','c','f','m','w','y','g','p','b','v','k','j','q','x','z'};



    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    /**
     * Constructor builds a custom Huffman tree from a message.
     *
     * STEPS YOU MUST COMPLETE:
     *
     * 1. Count the frequency of each character
     *      -> call createSymbols(message)
     *
     * 2. Build the Huffman tree
     *      -> call buildTree(symbols)
     *
     * 3. Create the lookup table
     *      -> initialize dataTable
     *
     * 4. Build the binary encoding table recursively
     *      -> call buildFrequencyTable(...)
     *
     * @param message original text used to build the Huffman tree
     */
    public HuffmanTree(String message) {

        // TODO STEP 1:
        // Call createSymbols(message)
        //
        // Store the returned HuffData[] array in a variable.
        //
        // Suggested variable name:
        // symbols
        HuffData[] symbols = createSymbols(message);
        


        // TODO STEP 2:
        // Call buildTree(symbols)
        //
        // This method should construct the complete Huffman tree
        // and store it in huffTree.
        buildTree(symbols);



        // TODO STEP 3:
        // Initialize dataTable as an empty ArrayList.
        dataTable = new ArrayList<>();


        // TODO STEP 4:
        // Build the Huffman encoding lookup table.
        //
        // Call buildFrequencyTable(...)
        //
        // Pass the ROOT NODE of the Huffman tree.
        //
        // HINT:
        // huffTree.root
        buildFrequencyTable(huffTree.root);



    }



    // =========================================================
    // DECODE METHOD
    // =========================================================

    /**
     * Decodes a binary Huffman string back into text.
     *
     * HOW DECODING WORKS:
     *
     * Start at the root of the Huffman tree.
     *
     * Read one bit at a time:
     *
     * 0 -> go LEFT
     * 1 -> go RIGHT
     *
     * Once you reach a LEAF node:
     * - append that character to the decoded message
     * - reset back to the root
     *
     * Continue until all bits are processed.
     *
     * --------------------------------------------------------
     * EXAMPLE
     * --------------------------------------------------------
     * Encoded string:
     * 0110110
     *
     * Traverse the tree according to the bits until leaf nodes
     * are reached repeatedly.
     *
     * @param codedMessage binary string of 0's and 1's
     * @return decoded text message
     */
    @Override
    public String decode(String codedMessage) {

        // TODO:
        // Handle null input.
        //
        // If codedMessage is null:
        // return null.
        if (codedMessage == null) return null;



        // TODO:
        // Create a StringBuilder to store the decoded message.
        //
        // Suggested variable name:
        // sb
        StringBuilder sb = new StringBuilder();


        // TODO:
        // Create a BinaryTree<HuffData> variable that starts
        // at the root Huffman tree.
        //
        // This variable will move through the tree while decoding.
        //
        // Suggested variable name:
        // currentTree
        BinaryTree<HuffData> currentTree = new BinaryTree<>(huffTree.root);



        // TODO:
        // Loop through every character in codedMessage.
        //
        // For each bit:
        //
        // If the bit is '1'
        //      move to the RIGHT subtree
        //
        // Else if the bit is '0'
        //      move to the LEFT subtree
        //
        // HINT:
        // use currentTree and getRightSubtree()
        // use currentTree and getLeftSubtree()
        for (int i = 0; i < codedMessage.length(); i++)
        {
            if (codedMessage.charAt(i) == '1')
            {
                currentTree = currentTree.getRightSubtree();
            }
            else if (codedMessage.charAt(i) == '0')
            {
                currentTree = currentTree.getLeftSubtree();
            }
            
            // TODO:
            // After moving through the tree,
            // check if the current node is a LEAF.
            //
            // If it IS a leaf:
            //
            // 1. Get the HuffData object stored there
            // 2. Append the symbol to the StringBuilder
            // 3. Reset currentTree back to huffTree
            //
            // HINT:
            // use currentTree and isLeaf()
            // use currentTree and getData()
            if (currentTree.isLeaf())
            {
                sb.append(currentTree.getData().symbol);
                currentTree = new BinaryTree<>(huffTree.root);
            }
        }

        // TODO:
        // Return the completed decoded string.
        return sb.toString(); 
    }



    // =========================================================
    // ENCODE METHOD
    // =========================================================

    /**
     * Encodes a normal text message into Huffman binary.
     *
     * HOW ENCODING WORKS:
     *
     * For each character in the message:
     * - search the frequency table
     * - find the matching binary code
     * - append the binary code to the output
     *
     * Example:
     *
     * Message:
     * CAB
     *
     * Table:
     * C -> 11
     * A -> 0
     * B -> 10
     *
     * Encoded Result:
     * 11010
     *
     * @param message original text
     * @return encoded binary string
     */
    @Override
    public String encode(String message) {

        // TODO:
        // Create a StringBuilder to store the encoded result.
        StringBuilder encodedMessage = new StringBuilder();


        // TODO:
        // Loop through every character in the message.
        //
        // Suggested variable:
        // currentChar
        char currentChar;
        
        for (int i = 0; i < message.length(); i++)
        {
            // TODO:
            // For EACH character,
            // loop through the dataTable.
            //
            // Compare:
            // currentChar
            // with
            // dataTable, get method, and symbol
            currentChar = message.charAt(i);
            
            for (int j = 0; j < dataTable.size(); j++)
            {
                // TODO:
                // If the symbols match:
                //
                // Get the Huffman binary code from the table
                // and append it to the StringBuilder.
                //
                // HINT:
                // dataTable, get method, and frequency
                if (currentChar == dataTable.get(j).symbol)
                {
                    encodedMessage.append(dataTable.get(j).frequency);
                }
                
            }
        }


        // TODO:
        // Return the final encoded string.

        return encodedMessage.toString();
    }



    // =========================================================
    // BUILD TREE METHOD
    // =========================================================

    /**
     * Builds the Huffman tree using a PriorityQueue.
     *
     * HUFFMAN TREE BUILDING ALGORITHM:
     *
     * 1. Put every symbol into a priority queue
     *    ordered by frequency.
     *
     * 2. Repeatedly:
     *      - remove the TWO smallest trees
     *      - combine them into a new tree
     *      - insert the new tree back into the queue
     *
     * 3. Continue until ONE tree remains.
     *
     * That final tree is the Huffman tree.
     *
     * @param symbols array of HuffData objects
     */
    private void buildTree(HuffData[] symbols) {

        // TODO STEP 1:
        // Create a PriorityQueue of BinaryTree<HuffData>.
        //
        // Use CompareHuffmanTrees as the comparator.
        //
        // Suggested variable name:
        // theQueue
        
        // This priority queue is of type BinaryTree, which is of type HuffData.
        // In order for the priority queue to have an order based on what I want,
        // I need to create the comparator. That is why the private static class,
        // CompareHuffmanTrees is used here.
        PriorityQueue<BinaryTree<HuffData>> theQueue = new PriorityQueue<>(new CompareHuffmanTrees());


        // TODO STEP 2:
        // Loop through every HuffData object in symbols.
        //
        // For each one:
        // create a BinaryTree containing ONLY that symbol
        //
        // Then add it to the priority queue.
        //
        // HINT:
        // creates a new instance of the BinaryTree class parameterized with HuffData, where the constructor is called with three arguments: data as the root node's value, and null for both the left and right child subtrees, meaning the new tree instance contains a single root node with no children.
        for (HuffData symbol : symbols)
        {
            theQueue.add(new BinaryTree<HuffData>(symbol, null, null));
        }


        // TODO STEP 3:
        // Continue looping while the queue has MORE than 1 tree.
        //
        // Each iteration:
        //
        // 1. Remove the two smallest trees
        // 2. Get their weights
        // 3. Add the weights together
        // 4. Create a NEW parent HuffData node
        // 5. Create a NEW BinaryTree with:
        //      - parent as root
        //      - left subtree
        //      - right subtree
        // 6. Add the new tree back into the queue
        while (theQueue.size() > 1)
        {
            BinaryTree<HuffData> leftSubtree = theQueue.poll();
            BinaryTree<HuffData> rightSubtree = theQueue.poll();
            double pairedWeight = leftSubtree.getData().weight + rightSubtree.getData().weight;
            HuffData parentNode = new HuffData(pairedWeight, null);
            theQueue.add(new BinaryTree<HuffData>(parentNode, leftSubtree, rightSubtree));
        }


        // TODO STEP 4:
        // When finished,
        // the queue contains ONE tree only.
        //
        // Remove it from the queue and store it in huffTree.
        huffTree = theQueue.poll();


    }



    // =========================================================
    // CREATE SYMBOLS METHOD
    // =========================================================

    /**
     * Counts the frequency of valid characters in the message.
     *
     * Example:
     *
     * Message:
     * "HELLO"
     *
     * Frequencies:
     * H -> 1
     * E -> 1
     * L -> 2
     * O -> 1
     *
     * @param message original message
     * @return array of HuffData objects
     */
    private HuffData[] createSymbols(String message) {

        // TODO:
        // Create an ArrayList<HuffData>.
        //
        // Suggested name:
        // symbols
        ArrayList<HuffData> symbols = new ArrayList<>();


        // TODO:
        // Create an int array to store character counts.
        //
        // The size should match the number of valid characters.
        int[] charCount = new int[validCharacters.length];


        // TODO:
        // Loop through every character in the message.
        //
        // For each character:
        //
        // 1. Check if it exists in validCharacters
        // 2. Find its index
        // 3. Increment the matching count
        //
        // HINT:
        // Arrays.asList(validCharacters).contains(...)
        // Arrays.asList(validCharacters).indexOf(...)
        for (int i = 0; i < message.length(); i++)
        {
            boolean hasSameChar = Arrays.asList(validCharacters).contains(message.charAt(i));
            
            if (hasSameChar)
            {
                int indexOfChar = Arrays.asList(validCharacters).indexOf(message.charAt(i));
                
                charCount[indexOfChar] += 1;
            }
        }


        // TODO:
        // Loop through the count array.
        //
        // For every count > 0:
        //
        // Create a HuffData object and add it to symbols.
        //
        // HuffData stores:
        // - frequency
        // - character
        for (int i = 0; i < charCount.length; i++)
        {
            if (charCount[i] > 0)
            {
                symbols.add(new HuffData(charCount[i], validCharacters[i]));
            }
        }


        // TODO:
        // Create a HuffData[] array sized to the number
        // of valid symbols discovered.
        HuffData[] returnArray = new HuffData[symbols.size()];


        // TODO:
        // Copy all HuffData objects from the ArrayList
        // into the array.
        for (int i = 0; i < returnArray.length; i++)
        {
            returnArray[i] = symbols.get(i);
        }



        // TODO:
        // Return the HuffData[] array.

        return returnArray; 
    }



    // =========================================================
    // BUILD FREQUENCY TABLE WRAPPER
    // =========================================================

    /**
     * Wrapper method for recursive traversal.
     *
     * This method simply starts recursion with:
     * an empty binary string.
     *
     * @param root root node of Huffman tree
     */
    private void buildFrequencyTable(BinaryTree.Node<HuffData> root) {

        // TODO:
        // Create an empty String variable.
        //
        // Suggested name:
        // s
        String s = "";


        // TODO:
        // Call the recursive version of buildFrequencyTable.
        //
        // Pass:
        // 1. root
        // 2. empty string
        buildFrequencyTable(root, s);
    }



    // =========================================================
    // RECURSIVE BUILD FREQUENCY TABLE
    // =========================================================

    /**
     * Recursively traverses the Huffman tree to build
     * character -> binary code mappings.
     *
     * TRAVERSAL RULES:
     *
     * LEFT  = append "0"
     * RIGHT = append "1"
     *
     * LEAF NODE:
     * Store:
     * - character
     * - completed binary path
     *
     * Example:
     *
     * Path:
     * Left -> Right -> Left
     *
     * Binary:
     * 010
     *
     * @param node current node
     * @param s current binary path
     */
    private void buildFrequencyTable(BinaryTree.Node<HuffData> node, String s) {
        
        // TODO:
        // Check if the node has BOTH left and right children.
        //
        // If it DOES:
        //
        // Recursively go LEFT and append "0"
        //
        // Recursively go RIGHT and append "1"
        if (node.left != null && node.right != null)
        {
            buildFrequencyTable(node.left, s + "0");
            buildFrequencyTable(node.right, s + "1");
            
        }
        // TODO:
        // Otherwise,
        // this node is a LEAF node.
        //
        // Create a new FrequencyTable object using:
        // - node.data.symbol
        // - s
        //
        // Add it to dataTable.
        else
        {
            dataTable.add(new FrequencyTable(node.data.symbol, s));
        }
        
    }



    // =========================================================
    // HUFFDATA CLASS
    // =========================================================

    /**
     * Represents data stored inside each Huffman tree node.
     *
     * Stores:
     * - frequency (weight)
     * - character symbol
     *
     * Internal parent nodes will often contain:
     * symbol = null
     */
    public static class HuffData {

        // TODO:
        // Create a double variable named weight.
        // This stores character frequency.
        double weight;


        // TODO:
        // Create a Character variable named symbol.
        // This stores the actual character.
        char symbol;

        /**
         * Constructor
         *
         * @param weight frequency
         * @param symbol character
         */
        public HuffData(double weight, Character symbol) {
            // TODO:
            // Store parameters into instance variables.
            this.weight = weight;
            if (symbol != null) this.symbol = symbol;
            
        }
    }



    // =========================================================
    // COMPARATOR CLASS
    // =========================================================

    /**
     * Comparator used by the PriorityQueue.
     *
     * Trees with SMALLER weights should come first.
     */
    private static class CompareHuffmanTrees implements Comparator<BinaryTree<HuffData>> {

        /**
         * Compare two Huffman trees by root weight.
         *
         * @param treeLeft left tree
         * @param treeRight right tree
         * @return
         * negative if left < right
         * zero if equal
         * positive if left > right
         */
        @Override
        public int compare(BinaryTree<HuffData> treeLeft, BinaryTree<HuffData> treeRight) {

            // TODO:
            // Get the weight from BOTH trees.
            //
            // HINT:
            // treeLeft.getData().weight
            double leftWeight = treeLeft.getData().weight;
            double rightWeight = treeRight.getData().weight;


            // TODO:
            // Use Double.compare(...)
            // to compare the two weights.
            //
            // Return the result.

            return Double.compare(leftWeight, rightWeight);
        }
    }



    // =========================================================
    // FREQUENCY TABLE CLASS
    // =========================================================

    /**
     * Stores:
     * Character -> Huffman Binary Code
     *
     * Example:
     * A -> 010
     */
    public class FrequencyTable {

        // TODO:
        // Create a Character variable named symbol.
        public char symbol;
        // TODO:
        // Create a String variable named frequency.
        //
        // This stores the binary Huffman code.
        public String frequency;

        /**
         * Constructor
         *
         * @param symbol character
         * @param frequency binary code
         */
        public FrequencyTable(Character symbol, String frequency) {
            // TODO:
            // Store parameters into instance variables.
            this.symbol = symbol;
            this.frequency = frequency;
        }
    }

}
