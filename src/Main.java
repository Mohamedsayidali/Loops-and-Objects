/*

    Part 1: Loops
In your main() method, create a while loop that prints numbers 10 to 20. Do the same thing using a do-while loop.



Part 2: Classes and Objects
Use what you learned today to build the part of Instagram that handles reels.

Create a class called Reel and give it the following properties
public String user --> this is the user who created the reel
public int lengthInSeconds --> this is the length in seconds
public boolean isPublished --> this boolean tells us if the reel has been published or not
In your Main class' main() method, create two reel objects (reel1 and reel2). Assign properties to them and print each value.




 */
public class Main {
    public static void main(String[] args) {
        int i = 10;
        while (i <= 20) {
            System.out.println(i);
            i++;
        }
        int j = 10;
        do {
            System.out.println(j);
            j++;
        } while (j <= 20);


        System.out.println();


        Reel reel1 = new Reel("Mohamed", 60 , true);
        Reel reel2 = new Reel("Ali", 40 , false);

        System.out.println(reel1.user);
        System.out.println(reel1.lengthInSeconds);
        System.out.println(reel1.isPublished);

        System.out.println();

        System.out.println(reel2.isPublished);
        System.out.println(reel2.user);
        System.out.println(reel2.lengthInSeconds);


    }
}
