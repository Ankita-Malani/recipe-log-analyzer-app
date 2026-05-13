package com.cgi.app.loganalyzer.service;
import com.cgi.app.common.constants.AppConstants;
import com.cgi.app.loganalyzer.model.LogEvent;
import com.cgi.app.loganalyzer.model.LogResponse;
import com.cgi.app.loganalyzer.parser.LogParser;
import com.cgi.app.loganalyzer.reader.LogReader;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class LogServiceImpl implements LogService{

    private final LogReader logReader;
    private final LogParser logParser;

    @Override
    public List<LogResponse> getTopLogs(String type,
                                        int topN) throws IOException {

        List<String> lines = logReader.readAllLines(AppConstants.FILE_PATH);
        Map<String, Long> frequencyMap = new HashMap<>();
        for (String line : lines) {
            Optional<LogEvent> parsedEvent = logParser.parse(line);
            if (parsedEvent.isPresent())
                continue;
            LogEvent event = parsedEvent.get();
            if (!event.getLevel().equalsIgnoreCase(type)) {
                continue;
            }
            frequencyMap.put(
                    event.getMessage(),
                    frequencyMap.getOrDefault(event.getMessage(), 0L) + 1
            );
        }
        return frequencyMap.entrySet()
                .stream()
                .sorted((a, b) ->
                        b.getValue().compareTo(a.getValue()))
                .limit(topN)
                .map(entry ->
                        new LogResponse(
                                entry.getKey(),
                                entry.getValue()))
                .collect(Collectors.toList());
    }
}
