package com.tarunvoora.todoapp.controller;


import com.tarunvoora.todoapp.dto.TodoRequest;
import com.tarunvoora.todoapp.model.Todo;
import com.tarunvoora.todoapp.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

//    @GetMapping
//    public List<Todo> list() {
//        return service.listAll();
//    }

//    @PostMapping
//    public Todo create(@RequestBody TodoRequest todoRequest) {
//        return service.create(todoRequest);
//    }


    @GetMapping
    public List<Todo> list(@RequestParam(value = "completed", required = false) Boolean completed) {
        if (completed == null) return service.listAll();
        return service.findByCompleted(completed);
    }


    @PostMapping
    public ResponseEntity<Todo> create(@Valid @RequestBody TodoRequest req){
        Todo created = service.create(req);
        return ResponseEntity.created(URI.create("/api/todos/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public Todo get(@PathVariable Long id) {
         return  service.getById(id);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @Valid @RequestBody TodoRequest todoRequest) {
        return service.update(id, todoRequest);
    }

//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id) {
//        service.delete(id);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
