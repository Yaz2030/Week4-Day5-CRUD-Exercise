package com.springbootintuwaiqbootcamp.week4day5exercisecrud.Controller;

import com.springbootintuwaiqbootcamp.week4day5exercisecrud.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.week4day5exercisecrud.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/task")
public class Conroller {


    ArrayList<Task> tasks = new ArrayList<>();
    private int nextID = 1;

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task){
        task.setID(String.valueOf(nextID));
        tasks.add(task);
        nextID++;
        return new ApiResponse("Task added successfully");
    }


    @GetMapping("/get")
    public List<Task> getAllTasks(){
        return tasks;
    }


    @PutMapping("/change/{index}")
    public ApiResponse updateTask(@PathVariable int index, @RequestBody Task task){
        task.setID(tasks.get(index).getID());
        tasks.set(index, task);
        return new ApiResponse("Task updated successfully");
    }


    @DeleteMapping("/remove/{index}")
    public ApiResponse removeTask(@PathVariable int index){
        tasks.remove(index);
        return new ApiResponse("Task deleted successfully");
    }



    @PutMapping("/change/status/{index}")
    public ApiResponse changeStatus(@PathVariable int index){
        tasks.get(index).setStatus(!tasks.get(index).isStatus());
        return new ApiResponse("Change the status was successfully");
    }


    @GetMapping("/get/task/{title}")
    public Task getTask(@PathVariable String title){
        for (Task task : tasks){
            if (task.getTitle().equalsIgnoreCase(title)){
                return task;
            }
        }

        return null;
    }



}
