package duck;

public class Task3 {
    public void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
        } catch (NullPointerException e) {
            System.out.println("Поймали NPE внутри getDetails");
        }
    }
}