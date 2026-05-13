package com.cgi.app.loganalyzer.service;

import com.cgi.app.loganalyzer.model.LogResponse;

import java.io.IOException;
import java.util.List;

public interface LogService {
    List<LogResponse> getTopLogs(String type,
                                 int topN) throws IOException;
}
