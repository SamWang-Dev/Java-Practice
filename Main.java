public class Main {
    public static void main(String[] args) {
        //定義變數(記得加雙引號，記得取英文名子)
        String myName = "王明善";
        int id = 31108;
        int age = 27;
        String jobTitle = "一線三星 警員";
        boolean isWorking = true;

        //輸出資料用(用 + 號把標籤跟變數黏再一起)
        System.out.println("=== 警員資料卡 ===");
        System.out.println("姓名:" +myName);
        System.out.println("編號:" + id);
        System.out.println("年齡:" + age);
        System.out.println("職稱:" + jobTitle);
        System.out.println("執勤中:" + isWorking);
    }
}