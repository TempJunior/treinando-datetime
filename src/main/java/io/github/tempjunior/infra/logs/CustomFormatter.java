package io.github.tempjunior.infra.logs;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;

public class CustomFormatter extends Formatter {
    private static final DateTimeFormatter TS_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    @Override
    public String format(LogRecord record) {
        ZonedDateTime dateTime = Instant.ofEpochMilli(record.getMillis()).atZone(ZoneId.systemDefault());
        String timestamp = dateTime.format(TS_FORMAT);
        String level = String.format("%-5s", record.getLevel().getName()); // pad right to 5 chars
        String message = formatMessage(record);
        String thrown = "";
        if (record.getThrown() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(System.lineSeparator());
            var sw = new java.io.StringWriter();
            var pw = new java.io.PrintWriter(sw);
            record.getThrown().printStackTrace(pw);
            pw.flush();
            sb.append(sw.toString());
            thrown = sb.toString();
        }
        return String.format("[%s] [%s] %s%s%n", timestamp, level, message, thrown);
    }
}
