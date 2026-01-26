package day04_inventory;

import java.util.Scanner;

public class StockSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. 在這裡定義 stock = 5 (不可以放在 while 裡面！)
        int stock = 5;

        System.out.println("=== 裝備管理系統 ===");

        while (true) {
            System.out.print("輸入姓名 (exit結束): ");
            // 2. 接收姓名 String name = ...
            String name = scanner.next();

            // 3. 檢查 exit (break)
            if (name.equals("exit")) {
                System.out.println("系統關閉");
                break;
            }

            System.out.print("是否執勤中 (true/false): ");
            // 4. 接收狀態 boolean isOnDuty = ...
            boolean isOnDuty = scanner.nextBoolean();

            // 5. 雙重審核邏輯
            if (isOnDuty) {
                // 第一關過了：他在上班
                // 現在檢查第二關：還有貨嗎？ (stock > 0)
                if (stock > 0) {
                    // 有貨！做三件事：
                    // 1. 扣庫存 (stock--)
                    stock--;
                    // 2. 印出成功訊息
                    System.out.println("領取成功! 剩餘: " + stock);
                } else {
                    // 沒貨了...
                    System.out.println("庫存不足!");
                }
            } else {
                // 第一關沒過：他在休假
                System.out.println("駁回! 非執勤時間");
            }
        }
    }
}