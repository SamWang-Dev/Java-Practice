public class Main {
    public static void main(String[] args) {
        //1. 定義員警狀態
        String policeName = "王明善";
        // 試著把這裡改成 false 看看結果如何
        boolean isOnDuty = false;

        System.out.println("=== 裝備領用系統啟動 ===");
        System.out.println("申請人：" + policeName);
        System.out.println("狀態檢查中...");

        //2. 邏輯核心判斷(請填空)
        // 這裡的 ??? 要填入什麼變數?
        if (isOnDuty) {
            // 如果是 true (上班中)
            System.out.println("✅ 核可！准許領用 PPQ M2 手槍一把");
            System.out.println("系統紀錄：領用時間 20:00");
        } else{
            // 如果是 false (休假中)
            System.out.println("❌ 駁回！非勤務時間。");
            System.out.println("警告：請勿違規領用裝備！");
        }
        System.out.println("=== 系統結束 ===");
        }
    }
