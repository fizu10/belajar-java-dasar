public class perulangan {
    public static void main(String[] args) {
        for(var i = 0; i < 10; i++){
            System.out.println("ini iterasi ke-" + (i+1));
        }
        System.out.println("");

        //while
        var n = 0;
        while(n < 10){
            System.out.println("ini iterasi 2 ke-" + (n+1));

            n++;
        }
        System.out.println();

        //do while
        do {
            System.out.println("iterasi ke-"+n);
            n--;
        } while(n >= 0);
        System.out.println();

        //for each untuk array
        int[] arrInt = {
            2,3,5,4,6,7,5
        };

        for(var number: arrInt){
            System.out.println(number);
        }
    }
}
