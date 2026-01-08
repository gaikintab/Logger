import java.time.LocalDateTime;

public class SimpleLogger implements Logger {

    public void log(String msg){
        String now = String.valueOf(LocalDateTime.now());
        System.out.println("[" + now + "]" + " <" + msg + ">");
    }
}
