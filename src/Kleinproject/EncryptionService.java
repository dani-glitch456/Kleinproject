package Kleinproject;

public class EncryptionService {

    private static final int SHIFT = 3;

    public String encrypt(String text) {
        return caesarCipher(text, SHIFT);
    }

    public String decrypt(String text) {
        return caesarCipher(text, 26 - SHIFT);
    }

    private String caesarCipher(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                result.append((char) ((c - base + shift) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
