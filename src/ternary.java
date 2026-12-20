public class ternary {
    public static void main(String[] args) {
        var nilai = 75;
        String ucapan;

        if(nilai >= 75){
            ucapan = "keren";
        }else {
            ucapan = "skip";
        }
        System.out.println(ucapan);

        //pake ternary
        ucapan = nilai >= 75 ? "keren ternary" : "skip ternary";
        System.out.println(ucapan);
    }

    
}
