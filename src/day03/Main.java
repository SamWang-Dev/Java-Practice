package day03; // 這是門牌號碼，代表這支程式住在 day03

import java.util.Scanner; // 拿來聽你打字的工具

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // 啟動聽診器

        System.out.println("=== 警用裝備系統 V2.0 (輸入 exit 關閉系統) ===");

        // 這是「無窮迴圈」，它會一直跑，直到你喊停
        while (true) {
            System.out.print("\n請輸入員警姓名 (輸入 exit 離開): ");
            String name = scanner.next(); // 等待你輸入名字

            // 檢查是不是要下班了
            if (name.equals("exit")) {
                System.out.println("系統關閉。辛苦了！");
                break; // 看到 exit 就跳出去，程式結束
            }

            System.out.print("目前是否勤務中? (輸入 true 或 false): ");
            // 注意：這裡如果輸入不是 true/false 的字，程式會報錯崩潰
            boolean isOnDuty = scanner.nextBoolean();

            // 邏輯判斷
            if (isOnDuty) {
                System.out.println("✅ " + name + " 核可！准許領槍。");
            } else {
                System.out.println("❌ " + name + " 駁回！非服勤時間。");
            }

        } // while 迴圈結束
    }
}