package com.example.todolist.repository;

import com.example.todolist.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// JpaRepository<Entity클래스, PK타입>을 상속받으면 끝!
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // 아무것도 안 써도 save, findAll, findById, delete 등이 이미 다 들어있습니다.
}