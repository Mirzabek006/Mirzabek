import java.io.IOException;
import java.util.logging.LogManager;

public class Main {
    static {
        try {
            LogManager.getLogManager().readConfiguration(com.sun.tools.javac.Main.class.getResourceAsStream("/logging.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {

    }
}