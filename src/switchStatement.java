public class switchStatement {
    public static void main(String[] args) {
        var nilai = "a";

        switch (nilai) {
            case "A":
                System.out.println("lu pinter");
                break;
            case "B":
            case "C":
                System.out.println("mid lahh");
                break;
            case "D":
                System.out.println("belajar kocak");
                break;
            default:
                System.out.println("lu orang mana dah");
                break;
        }

        // sama aja namun tidak menggunakan break dan menambahkan "->"
        switch (nilai) {
            case "A" -> System.out.println("lu pinter");
            case "B", "C"-> System.out.println("mid lahh");  
            case "D"-> System.out.println("belajar kocak");       
            default -> { //kurung kurawal optional
                System.out.println("lu orang mana dah");
            }
        }

        String ucapan;
        switch (nilai) {
            case "A" -> ucapan = "lu pinter";
            case "B", "C"-> ucapan = "mid lahh";  
            case "D"-> ucapan = "belajar kocak";       
            default -> {
                ucapan = "lu orang mana dah";
            }
        }
        System.out.println(ucapan);

    }
}
