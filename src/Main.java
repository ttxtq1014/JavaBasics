public class Main {
    public static void main(String[] args) {
        int input = 0;
        int comp = (int)(Math.random() * 3);
        System.out.println("电脑出：" + comp);
        System.out.println((input - comp + 3) % 3 );
    }
}