package com.cgi.app.loganalyzer.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.cgi.app.loganalyzer.model.LogResponse;
import com.cgi.app.loganalyzer.service.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Log Analyzer APIs")
public class LogController {

    private final LogService logService;

    @GetMapping("/logs/top")
    @Operation(summary = "Get logs")
    public List<LogResponse> getTopLogs(
            @RequestParam String type,
            @RequestParam(defaultValue = "5") int topN
    ) throws IOException {
        return logService.getTopLogs(type, topN);
    }
}
