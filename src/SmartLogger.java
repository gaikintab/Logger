import java.time.LocalDateTime;

public class SmartLogger implements Logger {
    int counter = 1;
    String pref;

    public void log(String msg){
        String now = String.valueOf(LocalDateTime.now());
        if (msg.toLowerCase().contains("error")){
            pref = "ERROR#";
        } else {
            pref = "INFO#";
        }
        pref += counter;
        counter++;
        System.out.println(pref + " [" + now + "]" + " <" + msg + ">");
    }
}
