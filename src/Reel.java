/*
    Create a class called Reel and give it the following properties
public String user --> this is the user who created the reel
public int lengthInSeconds --> this is the length in seconds
public boolean isPublished --> this boolean tells us if the reel has been published or not
In your Main class' main() method, create two reel objects (reel1 and reel2). Assign properties to them and print each value.





 */

public class Reel {
    public String user;
    public int lengthInSeconds;
    public boolean isPublished;

    public Reel(String user, int lengthInSeconds, boolean isPublished) {
        this.user = user;
        this.lengthInSeconds = lengthInSeconds;
        this.isPublished = isPublished;
    }


}
