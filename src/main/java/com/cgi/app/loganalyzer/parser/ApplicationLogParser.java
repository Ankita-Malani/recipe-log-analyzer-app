package com.cgi.app.loganalyzer.parser;

import com.cgi.app.loganalyzer.model.LogEvent;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Optional;

@Component
@Slf4j
public class ApplicationLogParser implements LogParser{

    private static final Pattern LOG_PATTERN = Pattern.compile(
            "^(\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2},\\d{3})\\s+" +
                    "(\\w+)\\s+" +
                    "\\[(.*?)\\]\\s+" +
                    "([^:]+):\\s+" +
                    "(.*)$"
    );

    @Override
    public Optional<LogEvent> parse(String line) {
        try {
            Matcher matcher = LOG_PATTERN.matcher(line);
            if (!matcher.matches()) {
                return Optional.empty();
            }

            LogEvent event = new LogEvent(
                    matcher.group(1), // timestamp
                    matcher.group(2), // level
                    matcher.group(3), // thread
                    matcher.group(4), // logger
                    matcher.group(5)  // message
            );

            return Optional.of(event);

        } catch (Exception ex) {
            log.error("Error parsing log line: {}", line, ex);
            return Optional.empty();
        }
    }
}
