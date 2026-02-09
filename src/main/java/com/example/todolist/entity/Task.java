package com.example.todolist.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "TB_TASK")
public class Task {

    @Id // PK (Primary Key) 지정
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto Increment (자동 번호 증가)
    @Column(name = "TASK_ID") // 컬럼 이름 명시
    private Long taskId;

    @Column(name = "TITLE", length = 100) // varchar(100)
    private String title;

    @Column(name = "DESCRIPTION", columnDefinition = "TEXT") // text 타입
    private String description;

    @Column(name = "PRITY_CD") // 우선순위 코드 (int)
    private Integer prityCd;

    @Column(name = "CATEGORY_CD") // 카테고리 코드 (int)
    private Integer categoryCd;

    @Column(name = "LIMIT_DATE") // 마감일시 (timestamp)
    private LocalDate limitDate;

    @Column(name = "STATUS") // 상태 (int)
    private Integer status;

    @CreationTimestamp // INSERT 시 자동으로 현재 시간 저장
    @Column(name = "CREATED_DT", updatable = false) // 생성일은 수정 불가
    private LocalDateTime createdDt;

    @UpdateTimestamp // UPDATE 시 자동으로 현재 시간 저장
    @Column(name = "UPDATED_DT")
    private LocalDateTime updatedDt;

    // 기본 생성자 (JPA 필수)
    public Task() {
    }

    // 데이터 넣을 때 편하게 쓰기 위한 생성자 (ID, 생성/수정일 제외)
    public Task(String title, String description, Integer prityCd, Integer categoryCd, LocalDate limitDate, Integer status) {
        this.title = title;
        this.description = description;
        this.prityCd = prityCd;
        this.categoryCd = categoryCd;
        this.limitDate = limitDate;
        this.status = status;
    }

    public void setCreatedDt(LocalDateTime createdDt) {
        this.createdDt = createdDt;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrityCd(Integer prityCd) {
        this.prityCd = prityCd;
    }

    public void setCategoryCd(Integer categoryCd) {
        this.categoryCd = categoryCd;
    }

    public void setLimitDate(LocalDate limitDate) {
        this.limitDate = limitDate;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setUpdatedDt(LocalDateTime updatedDt) {
        this.updatedDt = updatedDt;
    }

    public Integer getStatus() {
        return status;
    }

    public Long getTaskId() {
        return taskId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Integer getPrityCd() {
        return prityCd;
    }

    public Integer getCategoryCd() {
        return categoryCd;
    }

    public LocalDate getLimitDate() {
        return limitDate;
    }

    public LocalDateTime getCreatedDt() {
        return createdDt;
    }

    public LocalDateTime getUpdatedDt() {
        return updatedDt;
    }
}