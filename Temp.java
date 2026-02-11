public class Temp
{

    public static String Deck(String[] arr)
    {
        String[] shape = {"♣", "♦", "♥", "♠"};
        String[] number = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        // String[] deck = new String[52];

        for(int i = 0; i < shape.length; i++) {
            for(int j = 0; j < number.length; j++) {
                System.out.print(shape[i] + number[j] + " ");
            }
            System.out.println();
        }
        return "It worked";
    }

    public static void main (String[] args)
    {
        System.out.println("Hello There!");
        System.out.println(Deck(args));
    }
}