package day05_traffic;

import java.util.Scanner;

public class SpeedCamera {
    public static void main(String[] args) {
        // --- 工具準備 ---
        Scanner scanner=new Scanner(System.in);
        System.out.println("=== 交通違規判定系統 ===");

        // --- 輸入區intput ---
        System.out.println("請輸入該路段速限 (Limit): ");
        int limit=scanner.nextInt(); // 這是速限

        System.out.println("請輸入車輛時速 (Speed): ");
        int speed=scanner.nextInt(); // 這是車速

        // Todo 1 判斷是否超速
        if (limit<speed){
            // Todo 2 如果超速了，計算超速是多少(diff)
            int diff=speed-limit;

            // Todo 3 印出 " 超速! 超過多少km/h(diff)
            System.out.println("超速！超過 " + diff + "km/h");

        } else {
            // Todo 4 : 如果沒超速
            System.out.println("安全駕駛(Safe)");

        }
        // --- 結束 ---
        System.out.println("判定結束");
    }
}
