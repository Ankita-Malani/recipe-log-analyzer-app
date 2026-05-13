package com.cgi.app.loganalyzer.reader;

import java.io.IOException;
import java.util.List;

public interface LogReader {
    List<String> readAllLines(String source) throws IOException;
}
