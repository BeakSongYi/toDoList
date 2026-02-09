package com.example.todolist.entity;

public class TaskDTO {
    private String title;
    private String description;
    private String prityCd;
    private String categoryCd;
    private String limitDate;

    // 1. 기본 생성자 (JSON 변환을 위해 필수!)
    public TaskDTO() {
    }

    // 2. 전체 필드 생성자 (개발 편의를 위해 추가)
    public TaskDTO(String title, String description, String prityCd, String categoryCd, String limitDate) {
        this.title = title;
        this.description = description;
        this.prityCd = prityCd;
        this.categoryCd = categoryCd;
        this.limitDate = limitDate;
    }

    // 3. Getter / Setter
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPrityCd() {
        return prityCd;
    }

    public void setPrityCd(String prityCd) {
        this.prityCd = prityCd;
    }

    public String getCategoryCd() {
        return categoryCd;
    }

    public void setCategoryCd(String categoryCd) {
        this.categoryCd = categoryCd;
    }

    public String getLimitDate() {
        return limitDate;
    }

    public void setLimitDate(String limitDate) {
        this.limitDate = limitDate;
    }

    // 4. toString (디버깅 시 콘솔에서 데이터를 확인하기 위해 필요)
    @Override
    public String toString() {
        return "TaskDTO{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", prityCd='" + prityCd + '\'' +
                ", categoryCd='" + categoryCd + '\'' +
                ", limitDate='" + limitDate + '\'' +
                '}';
    }
}