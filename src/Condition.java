public class Condition {
    public static void main(String[] args) {
        var n = 86;
        var m = 70;

        if(n > m){
            if(n > 85 && n <= 100){
                System.out.println("lu pinter banget bro");
            } else {
                System.out.println("nilai kamu bagus");
            }
        } else if(n < m){
            if (n == 0) {
                System.out.println("nilai kamu 0 bro");
            } else if(n < 0){
                System.out.println("GETOUTT");
            } else {
                System.out.println("nilai kamu jelek");
            }
        } else {
            System.out.println("nilai kamu rata-rata");
        }
    }
}
