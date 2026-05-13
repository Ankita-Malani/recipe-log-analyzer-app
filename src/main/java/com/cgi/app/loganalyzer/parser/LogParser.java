package com.cgi.app.loganalyzer.parser;

import com.cgi.app.loganalyzer.model.LogEvent;

import java.util.Optional;

public interface LogParser {

    Optional<LogEvent> parse(String line);
}
