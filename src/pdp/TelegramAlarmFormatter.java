package pdp;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

public class TelegramAlarmFormatter extends Formatter {
    @Override
    public String format(LogRecord record){
      String message= "%s:[%d]::%s:[%s]".formatted(record.getLevel(), record.getLongThreadID(),record.getLoggerName(),record.getMessage());
      if(record.getThrown()!=null){
          Throwable thrown = record.getThrown();
          StringWriter out =  new StringWriter();
          PrintWriter writer = new PrintWriter(out);
          thrown.printStackTrace(writer);
          message+= "\n"+out;
      }
      return message;
    }
}
