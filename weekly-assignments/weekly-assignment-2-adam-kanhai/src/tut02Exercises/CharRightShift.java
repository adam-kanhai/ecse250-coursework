// the line below defines the package (i.e. folder) where the file lives.
package tut02Exercises;

public class CharRightShift {

    public static char charRightShift(char ch, int shift) {

        // Verify if the input is a lowercase letter
        if (ch < 'a' || ch > 'z') {
            return ch;
        }

        int position = ch - 'a';

        while (shift < 0) {
            shift = shift + 26;
        }

        int newPosition = (position + shift) % 26;

        return (char) ('a' + newPosition);
    }
}
