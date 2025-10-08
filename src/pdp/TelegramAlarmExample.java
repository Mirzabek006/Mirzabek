package pdp;

import com.sun.tools.javac.Main;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class TelegramAlarmExample {


    public static void main(String[] args) {
 TelegramAlarmHandler handler = new TelegramAlarmHandler();
 Logger logger = Logger.getLogger("MyTelegramLogger");
 logger.addHandler(handler);
 logger.info("Alik" );
 logger.severe("This is a severe message");
 try{
      A a=new A();
      a.a();
 }catch(Exception e){
     e.printStackTrace();
 }
    }
}
