class Solution {
    public int getRomanValue(char ch) {
        switch (ch) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    public int romanToInt(String s) {
        int total = 0;

        for (int i = 0; i < s.length(); i++) {
            int currentVal = getRomanValue(s.charAt(i));

            // Check if there is a next character and if it is larger than the current one
            if (i + 1 < s.length() && currentVal < getRomanValue(s.charAt(i + 1))) {
                total -= currentVal; // Subtract (e.g., 'I' before 'V' -> -1)
            } else {
                total += currentVal; // Add normally
            }
        }

        return total;
    }
}
