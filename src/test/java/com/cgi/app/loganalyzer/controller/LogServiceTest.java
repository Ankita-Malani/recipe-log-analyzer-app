package com.cgi.app.loganalyzer.controller;


import com.cgi.app.loganalyzer.model.LogResponse;
import com.cgi.app.loganalyzer.service.LogService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class LogServiceTest {

    @Autowired
    private LogService logService;

    @Test
    public void testGetTopErrors() throws Exception {
      //  List<LogResponse> result = logService.getTopLogs("ERROR", 3);
        //assertNotNull(result);
    }
}
