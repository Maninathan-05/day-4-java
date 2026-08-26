public class WhileExample {
    public static void main(String[] args) {
        // Basic while loop
        int count = 0;
        while (count < 5) {
            System.out.println("Count: " + count);
            count++;
        }
        
        // Do-while loop
        int num = 0;
        do {
            System.out.println("Number: " + num);
            num++;
        } while (num < 3);
    }
}
