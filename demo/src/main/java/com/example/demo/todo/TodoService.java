package com.example.demo.todo;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
    private final TodoRepository repo;
    public TodoService(TodoRepository repo) {
        this.repo = repo;
    }
    public Page<Todo> list(Pageable pageable) {
        return repo.findAll(pageable);
    }
    public Todo get(Long id) {
        return repo.findById(id).orElseThrow(() -> new TodoNotFound(id));
    }
    public Todo create(@NotNull Todo t) {
        t.setId(null);
        return repo.save(t);
    }
    public Todo update(Long id, @NotNull Todo patch) {
        Todo cur = get(id);
        if (patch.getTitle() != null) cur.setTitle(patch.getTitle());
        cur.setDone(patch.isDone());
        return repo.save(cur);
    }
    public void delete(Long id) {
        repo.delete(get(id));
    }
}
