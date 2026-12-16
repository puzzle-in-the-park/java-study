package week1;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SplitBill {
    public static void main(String[] args) {
        long total = 100000;
        int cnt = 3;
        long remain = total % cnt;

        System.out.println("총액: " + total + "원 / " + cnt + "명");

        System.out.println("1인당: " + total / cnt + "원 (나머지 " + remain + "원은 총무 부담)");

        BigDecimal jpPrice = new BigDecimal("12345");

        BigDecimal exchange = new BigDecimal("9.1234");

        BigDecimal result = jpPrice.multiply(exchange).setScale(0, RoundingMode.HALF_UP);

        System.out.println("엔화 지출: " + jpPrice + "엔 x " + exchange + " = " + result + "원");

        ///////////////////////////////////////

        total = 100001;
        long div = total / (long)cnt;
        remain = total % (long)cnt;

        for (int i = 0; i<cnt; i++) {
            if (i < remain) {
                System.out.println(div + 1);
            } else {
                System.out.println(div);
            }
        }

    }
}
