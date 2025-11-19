/******************************************************************************
 *  Compilation:  javac GenomeCompressor.java
 *  Execution:    java GenomeCompressor - < input.txt   (compress)
 *  Execution:    java GenomeCompressor + < input.txt   (expand)
 *  Dependencies: BinaryIn.java BinaryOut.java
 *  Data files:   genomeTest.txt
 *                virus.txt
 *
 *  Compress or expand a genomic sequence using a 2-bit code.
 ******************************************************************************/

/**
 *  The {@code GenomeCompressor} class provides static methods for compressing
 *  and expanding a genomic sequence using a 2-bit code.
 *
 *  @author Robert Sedgewick
 *  @author Kevin Wayne
 *  @author Zach Blick
 *  @author David Lutch
 */
public class GenomeCompressor {

    public static final char TARGET1 = 'A';     // 00
    public static final char TARGET2 = 'G';
    public static final char TARGET3 = 'C';
    public static final char TARGET4 = 'T';
    public static final int BITS_PER_CHAR = 2;
    public static final int ESC1 = 0;
    public static final int ESC2 = 1;
    public static final int ESC3 = 2;
    public static final int ESC4 = 3;
    public static final int FOUR_BYTES = 32;
    /**
     * Reads a sequence of 8-bit extended ASCII characters over the alphabet
     * { A, C, T, G } from standard input; compresses and writes the results to standard output.
     */
    public static void compress() {
        // Read in the string and find the first instance of TARGET
        String s = BinaryStdIn.readString();
        int len = s.length();
        BinaryStdOut.write(len, FOUR_BYTES);

        // Write out each character
        for (int i = 0; i < len; i++) {
            if (s.charAt(i) == TARGET1) {
                BinaryStdOut.write(ESC1, BITS_PER_CHAR);
            }
            else if (s.charAt(i) == TARGET2) {
                BinaryStdOut.write(ESC2, BITS_PER_CHAR);
            }
            else if (s.charAt(i) == TARGET3) {
                BinaryStdOut.write(ESC3, BITS_PER_CHAR);
            }
            else if (s.charAt(i) == TARGET4) {
                BinaryStdOut.write(ESC4, BITS_PER_CHAR);
            }
        }
        BinaryStdOut.close();
    }

    /**
     * Reads a binary sequence from standard input; expands and writes the results to standard output.
     */
    public static void expand() {
        // Avoids having the extra A's at the end if they are present
        int len = BinaryStdIn.readInt();

        for (int i = 0; i < len; i++) {
            int expanded = BinaryStdIn.readInt(BITS_PER_CHAR);
            if (expanded == ESC1) {
                BinaryStdOut.write(TARGET1);
            }
            else if (expanded == ESC2) {
                BinaryStdOut.write(TARGET2);
            }
            else if (expanded == ESC3) {
                BinaryStdOut.write(TARGET3);
            }
            else if (expanded == ESC4) {
                BinaryStdOut.write(TARGET4);
            }
            else {
                BinaryStdOut.write(expanded);
            }
        }
        BinaryStdOut.close();
    }


    /**
     * Main, when invoked at the command line, calls {@code compress()} if the command-line
     * argument is "-" an {@code expand()} if it is "+".
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {

        if      (args[0].equals("-")) compress();
        else if (args[0].equals("+")) expand();
        else throw new IllegalArgumentException("Illegal command line argument");
    }
}