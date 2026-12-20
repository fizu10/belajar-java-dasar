public class methodArgument {
    public static void main(String[] args) {
        argument("angka", 2,4,3,5,4);
        argument(2,3,4,5,6);
    }

    //int... jadi bisa langsung inisialisasi saat memanggil method
    static void argument(String name, int... values){
        for(var angka: values){
            System.out.println(angka);
        }
        System.out.println();
    }

    //overloading adalah method dengan nama sama namun memiliki parameter yang berbeda
    static void argument(int... values){
        for(var angka: values){
            System.out.println(angka);
        }
    }
}
