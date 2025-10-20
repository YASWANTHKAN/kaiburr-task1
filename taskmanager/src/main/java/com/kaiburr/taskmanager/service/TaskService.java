package com.kaiburr.taskmanager.service;

import com.kaiburr.taskmanager.model.Task;
import com.kaiburr.taskmanager.model.TaskExecution;
import com.kaiburr.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Arrays;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository repo;

    public boolean isCommandSafe(String cmd) {
        String[] forbidden = {"rm ", "shutdown", "reboot", "sudo", "wget ", "curl "};
        return Arrays.stream(forbidden).noneMatch(cmd.toLowerCase()::contains);
    }

    public Task executeTask(String id) {
        Task task = repo.findById(id).orElseThrow();
        if (!isCommandSafe(task.getCommand())) {
            throw new RuntimeException("Unsafe command detected");
        }

        Instant start = Instant.now();
        String output = "Simulated execution of: " + task.getCommand();
        Instant end = Instant.now();

        TaskExecution exec = new TaskExecution();
        exec.setStartTime(start);
        exec.setEndTime(end);
        exec.setOutput(output);

        task.getTaskExecutions().add(exec);
        return repo.save(task);
    }
}
