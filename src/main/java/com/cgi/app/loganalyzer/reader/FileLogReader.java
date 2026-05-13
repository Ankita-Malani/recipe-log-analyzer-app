package com.cgi.app.loganalyzer.reader;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Component
@Slf4j
public class FileLogReader implements LogReader{

    @Override
    public List<String> readAllLines(String source) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(source))) {
            return br.lines().collect(Collectors.toList());
        } catch (IOException ex) {
            log.error("Error reading log file: {}", source, ex);
            throw ex;
        }
    }
}
