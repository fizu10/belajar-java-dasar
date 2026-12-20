public class scope {
    public static void main(String[] args) {
        String hell = "Hellnah";
        // System.out.println(hello);
        if(true){
            String hi = "hi";
            System.out.println(hi);
        }
        // System.out.println(hi);
        System.out.println(hell);
    }

    static void sahHello(String name){
        String hello = "Hello " + name;

        System.out.println(hello);
    }

    //hello dan hi variable tidak bisa di akses karena berada diluar scope
}
/**
 * 
 *  kerenn
 * @
 * @
 * 
 */