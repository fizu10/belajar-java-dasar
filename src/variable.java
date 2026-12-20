public class variable {
    public static void main(String[] args) {
        String nama;
        nama = "sudes";

        System.out.println(nama);

        int age = 19;
        String address = "poland";
        System.out.println(nama + " " + age + " from " + address);

        //nama berubah karena java mencompile dari atas ke bawah
        nama = "fizh";
        System.out.println(nama);

        //var
        // wajib langsung inisialisasi variable nya
        var age2 = 100;
        var nama2 = "sudes";
        var number = 23.4;

        //final
        final var program = "ini final";
        //final sudah tidak bisa dirubah
        System.out.println(program);
    }
}
