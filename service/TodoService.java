package com.example.todo.service;

import com.example.todo.model.Todo;
import com.example.todo.model.User;
import com.example.todo.repository.TodoRepository;
import com.example.todo.repository.UserRepository;
import com.example.todo.security.SecurityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TodoService {
    private final TodoRepository repo;
    private final UserRepository userRepo;

    public TodoService(TodoRepository repo, UserRepository userRepo) {
        this.repo = repo;
        this.userRepo = userRepo;
    }

    private User currentUser() {
        String username = SecurityUtils.getCurrentUsername();
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    public Todo create(Todo todo) {
        todo.setOwner(currentUser());
        return repo.save(todo);
    }

    public List<Todo> listAll() {
        return repo.findByOwner(currentUser());
    }

    public Todo getById(Long id) {
        Todo t = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
        if (!t.getOwner().getUsername().equals(SecurityUtils.getCurrentUsername())) {
            throw new RuntimeException("Unauthorized");
        }
        return t;
    }

    public Todo update(Long id, Todo newData) {
        Todo t = getById(id);
        if (newData.getTitle() != null) t.setTitle(newData.getTitle());
        if (newData.getDescription() != null) t.setDescription(newData.getDescription());
        t.setCompleted(newData.isCompleted());
        return repo.save(t);
    }

    public void delete(Long id) {
        Todo t = getById(id);
        repo.delete(t);
    }
}
