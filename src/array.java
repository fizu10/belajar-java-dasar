public class array {
    public static void main(String[] args) {
        String[] arrayString;
        arrayString = new String[3];

        arrayString[0] = "abc";
        arrayString[1] = "ffs";
        arrayString[2] = "svss";

        System.out.println(arrayString[0]);
        System.out.println(arrayString[1]);
        System.out.println(arrayString[2]);

        arrayString[2] = "budi";
        System.out.println(arrayString[2]);

        String[] arrayString2 = new String[3];

        int[] arrInt = new int[]{
            23, 43, 56, 54
        };

        long[] arrLong = {23L, 54L, 76L, 765L, 890L};

        System.out.println(arrLong.length);

        //untuk data bukan primitif bisa diganti dengan null
        arrayString[0] = null;
        System.out.println(arrayString[0]);

        //array 2 dimensi
        String[][] members = {
            {"sudes", "yoi", "kelazz"},
            {"chao", "yyaha", "yaa"},
            {"ih", "ah"}
        };
        System.out.println(members[1][2]);
        System.out.println(members[0][1]);
    }
}
