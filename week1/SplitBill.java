package week1;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class SplitBill {
    public static void main(String[] args) {
        long total = 100000;
        int cnt = 3;

        System.out.println("총액: " + total + " / " + cnt + "명");

        System.out.println("1인당: " + total / cnt + "원 (나머지 1원은 총무 부담)");

        BigDecimal jp_price = new BigDecimal("12345");

        BigDecimal exchange = new BigDecimal("9.1234");

        BigDecimal result = jp_price.multiply(exchange).setScale(0, RoundingMode.HALF_UP);

        System.out.println("엔화 지출: " + jp_price + "엔 x " + exchange + " = " + result + "원");

        ///////////////////////////////////////

        total = 100001;
        long div = total / (long)cnt;
        long remain = total % (long)cnt;

        for (int i = 0; i<cnt; i++) {
            if (i < remain) {
                System.out.println(div + 1);
            } else {
                System.out.println(div);
            }
        }

    }
}
