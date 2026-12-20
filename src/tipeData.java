public class tipeData {

    public static void main(String[] args) {

        // tipe data number

        byte number1 = 100;
        int number2 = 1000;
        short number3 = 10000;
        long number4 = 1000000000;
        long number5 = 10000000L;

        float number6 = 10.3f;
        double number7 = 100000.3;

        int decimal = 10;
        int hexa = 0xab4f;
        int binary = 0b1001010;

        //underscore hanya untuk pemisah dan untuk memudahkan membaca
        int sum = 1_000_000_000;
        long sum2 = 123_483_282;
        int sum3 = 2__3943__3;

        //konversi tipe data

        //widening casting (otomatis)
        byte iniByte = 100;
        short iniShort = iniByte;
        int iniInt = iniShort;
        long iniLong = iniInt;
        float iniFloat = iniLong;
        double iniDouble = iniFloat;

        //Narrowing casting (manual)
        float iniFloat2 = (float) iniDouble;
        long iniLong2 = (long) iniFloat2;
        int iniInt2 = (int) iniLong2;
        short iniShort2 = (short) iniInt2;
        byte iniByte2 = (byte) iniShort2;
        // apabila value pada variable out of range pada tipe data maka akan terjadi number overflow
        // dimana saat number mencapai akhir range tipe data maka number akan dimulai lagi dari awal 
        // hingga mencapai urutan value yang di konversi

        //character
        char e = 'E';
        char k = 'K';
        char o = 'O';

        System.out.println(e);
        System.out.println(k);
        System.out.println(o);

        System.out.print(e);
        System.out.print(k);
        System.out.println(o);

        //boolean

        boolean benar = true;
        boolean salah = false;

        System.out.println(benar);
        System.out.println(salah);
        System.out.println(!benar);

        //String

        String awal = "sudes ";
        String akhir = "fizh ";
        String full = awal + akhir + "Group";

        System.out.println(awal + akhir + "Group");
        System.out.println(full);
    }
    

   
}
