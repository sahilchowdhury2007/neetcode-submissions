class Solution {

    /* Algorithm:
    * a 2-digit number is randomly decided in encode 
    * subtracting the ones place digit from the tens place digit
    * reveals the number of places forward the letter will be shifted to
    * similar to a caesar cipher.
    */

    public String encode(List<String> strs) {
        // Generate a random 2-digit number (10 to 99)
        int key = java.util.concurrent.ThreadLocalRandom.current().nextInt(10, 100);
        int shift = (key / 10) - (key % 10);

        StringBuilder sb = new StringBuilder();
        // Store the 2-digit key at the very start of the encoded string
        sb.append(key);

        for (String s : strs) {
            sb.append(s.length()).append('#');
            for (int i = 0; i < s.length(); i++) {
                char shiftedChar = (char) (s.charAt(i) + shift);
                sb.append(shiftedChar);
            }
        }

        return sb.toString();
    }

    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.length() < 2) {
            return result;
        }

        // Extract the 2-digit key from the first two characters
        int key = Integer.parseInt(s.substring(0, 2));
        int shift = (key / 10) - (key % 10);

        // Start parsing strings after the 2-digit key
        int i = 2;
        while (i < s.length()) {
            int delimIndex = s.indexOf('#', i);
            int length = Integer.parseInt(s.substring(i, delimIndex));
            
            int start = delimIndex + 1;
            int end = start + length;
            
            StringBuilder original = new StringBuilder(length);
            for (int j = start; j < end; j++) {
                char unshiftedChar = (char) (s.charAt(j) - shift);
                original.append(unshiftedChar);
            }
            
            result.add(original.toString());
            i = end;
        }

        return result;
    }
}