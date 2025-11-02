public class Task2 {

    public static boolean isValidPassword(String password) {
        if (password == null) {
            return false;
        }

        if (password.length() < 8 || password.length() > 20) {
            return false;
        }

        if (password.contains(" ")) {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        char prevChar = 0;
        int sameCharCount = 1;
        int categoryStreak = 1;
        char prevCategory = 0;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            char category = getCategory(c);

            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowercase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (isSpecialChar(c)) {
                hasSpecial = true;
            }

            if (c == prevChar) {
                sameCharCount++;
                if (sameCharCount > 2) {
                    return false;
                }
            } else {
                sameCharCount = 1;
            }

            if (category == prevCategory && category != 0) {
                categoryStreak++;
                if (categoryStreak > 3) {
                    return false;
                }
            } else {
                categoryStreak = 1;
            }

            prevChar = c;
            prevCategory = category;
        }

        return hasUppercase && hasLowercase && hasDigit && hasSpecial;
    }

    private static char getCategory(char c) {
        if (Character.isUpperCase(c)) return 'U';
        if (Character.isLowerCase(c)) return 'L';
        if (Character.isDigit(c)) return 'D';
        if (isSpecialChar(c)) return 'S';
        return 0;
    }

    private static boolean isSpecialChar(char c) {
        return "!@#$%^&*()_+-=[]{}|;:'\",.<>/?`~".indexOf(c) != -1;
    }

    public static void main(String[] args) {
        String[] testPasswords = {
                "Abcd123!",
                "Abcd123!!",
                "Abcd1234!",
                "ABCDefgh!",
                "Abcdefgh1!",
                "Ab1!Ab1!Ab1!",
                "Aaa111!!!",
                "Pass word1!",
                "Ab1!",
                "A".repeat(21) + "1!",
                "password123!",
                "PASSWORD123!",
                "AbcdABCD!",
                "Abcd1234"
        };

        for (String pwd : testPasswords) {
            System.out.printf("Пароль: %-20s -> %s%n",
                    "\"" + pwd + "\"",
                    isValidPassword(pwd) ? "ВАЛИДНЫЙ" : "НЕВАЛИДНЫЙ");
        }
    }
}