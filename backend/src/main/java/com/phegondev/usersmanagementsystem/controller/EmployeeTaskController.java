package com.phegondev.usersmanagementsystem.controller;

import com.phegondev.usersmanagementsystem.entity.EmployeeTask;
import com.phegondev.usersmanagementsystem.repository.EmployeeTaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
@CrossOrigin(origins = "*")
public class EmployeeTaskController {

    @Autowired
    private EmployeeTaskRepository repository;

    @GetMapping
    public List<EmployeeTask> getAllTasks() {
        return repository.findAll();
    }

    @PostMapping
    public EmployeeTask createTask(@RequestBody EmployeeTask task) {
        task.setTotal(task.getMon() + task.getTue() + task.getWed() + task.getThu() + task.getFri() + task.getSat());
        return repository.save(task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @DeleteMapping
    public void deleteAllTasks() {
        repository.deleteAll();
    }



    @PostMapping("/{id}/dates")
    public EmployeeTask setDatesForTask(
            @PathVariable Long id,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {
        EmployeeTask task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        task.setStartDate(startDate);
        task.setEndDate(endDate);

        return repository.save(task);
    }

    @GetMapping("/{id}/dates")
    public ResponseEntity<Map<String, LocalDate>> getDatesForTask(@PathVariable Long id) {
        EmployeeTask task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        Map<String, LocalDate> dates = new HashMap<>();
        dates.put("startDate", task.getStartDate());
        dates.put("endDate", task.getEndDate());

        return ResponseEntity.ok(dates);
    }


    @GetMapping("/user/{userId}")
    public List<EmployeeTask> getTasksByUserId(@PathVariable Long userId) {
        return repository.findByOurUsersId(userId);
    }

    @PutMapping("/{id}/status")
    public EmployeeTask updateTaskStatus(@PathVariable Long id, @RequestParam String status) {
        EmployeeTask task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        task.setStatus(status);
        return repository.save(task);
    }
}