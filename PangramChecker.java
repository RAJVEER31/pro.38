public class PangramChecker {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog";
        if (isPangram(str)) {
            System.out.println(str+" is a Pangram");
        } else {
            System.out.println(str+" is not a Pangram");
        }
    }

    public static boolean isPangram(String str) {
        boolean[] alphabet = new boolean[26];
        int index = 0;
        str = str.toLowerCase();

        for (char c : str.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                index = c - 'a';
                alphabet[index] = true;
            }
        }

        for (boolean b : alphabet) {
            if (!b) {
                return false;
            }
        }
        return true;
    }
}
