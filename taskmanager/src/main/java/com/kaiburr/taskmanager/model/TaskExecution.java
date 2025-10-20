package com.kaiburr.taskmanager.model;

import lombok.Data;
import java.time.Instant;

@Data
public class TaskExecution {
    private Instant startTime;
    private Instant endTime;
    private String output;
}
