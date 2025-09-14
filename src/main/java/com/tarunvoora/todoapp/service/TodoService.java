package com.tarunvoora.todoapp.service;



import com.tarunvoora.todoapp.dto.TodoRequest;
import com.tarunvoora.todoapp.model.Todo;
import com.tarunvoora.todoapp.model.User;
import com.tarunvoora.todoapp.repository.TodoRepository;
import com.tarunvoora.todoapp.repository.UserRepository;
import com.tarunvoora.todoapp.security.SecurityUtils;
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

//    public Todo create(Todo todo) {
//        todo.setOwner(currentUser());
//        return repo.save(todo);
//    }

    public Todo create(TodoRequest req) {
        Todo t = new Todo();
        t.setTitle(req.getTitle());
        t.setDescription(req.getDescription());
        if (req.getCompleted() != null) t.setCompleted(req.getCompleted());
        t.setOwner(currentUser());
        return repo.save(t);
    }


    public List<Todo> listAll() {
        return repo.findByOwner(currentUser());
    }

    public Todo getById(Long id) {
        Todo t = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        System.out.println(t.toString());
        if (!t.getOwner().getUsername().equals(SecurityUtils.getCurrentUsername())) {
            throw new RuntimeException("Unauthorized");
        }
        return t;
    }

//    public Todo update(Long id, Todo newData) {
//        Todo t = getById(id);
//        if (newData.getTitle() != null) t.setTitle(newData.getTitle());
//        if (newData.getDescription() != null) t.setDescription(newData.getDescription());
//        t.setOwner(currentUser());
//        t.setCompleted(newData.isCompleted());
//        return repo.save(t);
//    }


    public Todo update(Long id, TodoRequest req) {
        Todo t = getById(id);
        if (req.getTitle() != null) t.setTitle(req.getTitle());
        if (req.getDescription() != null) t.setDescription(req.getDescription());
        if (req.getCompleted() != null) t.setCompleted(req.getCompleted());
//        t.setOwner(currentUser());
        return repo.save(t);
    }

    public void delete(Long id) {
        Todo t = getById(id);
        repo.delete(t);
    }

    public List<Todo> findByCompleted(boolean completed) {
        return repo.findByCompletedAndOwner(completed,currentUser());
    }
}
