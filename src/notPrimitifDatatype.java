public class notPrimitifDatatype {
    public static void main(String[] args) {
        Integer iniint = 100;
        Long inilong = 100L;

        Byte inibyte = null;
        System.out.println(inibyte);
        inibyte = 100;
        System.out.println(inibyte);

        //konversi dari primitif ke nonPrimitif
        int angka = 10;
        Integer angka2 = angka;
        System.out.println(angka2);

        short inishort = angka2.shortValue();
        long inilong4 = angka2.longValue();
    }
}
