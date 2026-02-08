package easy;

public class RomanToInteger {
    public static int romanToInt(String s) {
        int ans = 0, num = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            // Chuyển đổi ký tự sang số
            int current = switch (s.charAt(i)) {
                case 'I' -> 1;
                case 'V' -> 5;
                case 'X' -> 10;
                case 'L' -> 50;
                case 'C' -> 100;
                case 'D' -> 500;
                case 'M' -> 1000;
                default -> 0;
            };

            // Nếu số hiện tại < số đã xét trước đó (duyệt ngược từ phải sang)
            // thì thực hiện phép trừ, ngược lại thực hiện phép cộng
            if (current < num) {
                ans -= current;
            } else {
                ans += current;
            }
            num = current;
        }
        return ans;
    }

    static void main() {
        System.out.println(romanToInt("IVV"));
        System.out.println(romanToInt("IVI"));
    }
}
