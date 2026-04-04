package com.example.exercise.web.response;

import com.example.exercise.persistence.entity.Todo;

import java.time.LocalDate;
import java.time.LocalDateTime;

// TODOデータを返すためのレスポンスクラス
public class TodoResponse {

    // 主キー
    private Integer id;

    // TODOの内容
    private String description;

    // 期日
    private LocalDate deadline;

    // 完了済みフラグ
    private Boolean done;

    // 作成日時
    private LocalDateTime createdAt;

    // 更新日時
    private LocalDateTime updatedAt;

    // コンストラクタ
    public TodoResponse(Todo todo) {
        this.id = todo.getId();
        this.description = todo.getDescription();
        this.deadline = todo.getDeadline();
        this.done = todo.getDone();
        this.createdAt = todo.getCreatedAt();
        this.updatedAt = todo.getUpdatedAt();
    }

    // 以下、ゲッターおよびセッター
    
    public Integer getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public Boolean getDone() {
        return done;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
