package com.cgi.app.loganalyzer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LogEvent {

    private String timestamp;
    private String level;
    private String thread;
    private String logger;
    private String message;
}
