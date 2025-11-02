import java.util.*;

public class Task1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите A: ");
        int A = scanner.nextInt();
        System.out.print("Введите B: ");
        int B = scanner.nextInt();

        List<Integer> result = findNumbers(A, B);

        if (result.isEmpty()) {
            System.out.println("Нет чисел, удовлетворяющих условиям.");
        } else {
            System.out.println("Найденные числа:");
            for (int num : result) {
                System.out.println(num);
            }
        }

        scanner.close();
    }

    public static List<Integer> findNumbers(int A, int B) {
        List<Integer> result = new ArrayList<>();

        for (int num = A; num <= B; num++) {
            if (isPalindrome(num) && isPrime(sumOfDigits(num)) && hasRepeatedDigit(num)) {
                result.add(num);
            }
        }

        return result;
    }

    private static boolean isPalindrome(int num) {
        String s = String.valueOf(num);
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private static int sumOfDigits(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    private static boolean hasRepeatedDigit(int num) {
        String s = String.valueOf(num);
        Set<Character> seen = new HashSet<>();
        for (char c : s.toCharArray()) {
            if (!seen.add(c)) {
                return true;
            }
        }
        return false;
    }
}