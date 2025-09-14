package com.tarunvoora.todoapp.repository;


import com.tarunvoora.todoapp.model.Todo;
import com.tarunvoora.todoapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByCompletedAndOwner(boolean completed, User owner);
    List<Todo> findByOwner(User owner);

//    List<Todo> findByCompleted(boolean completed);

}
