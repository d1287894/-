package com.stms.backend;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.time.LocalDateTime;

// 1. 定義任務的樣子 (根據你的報告需求：名稱、優先級、狀態、時間) [cite: 158]
class Task {
    public String id;
    public String title;       // 任務名稱
    public String category;    // 分類 (日常/重要/緊急)
    public String priority;    // 優先級 (High/Medium/Low)
    public String status;      // 狀態 (Pending/Done)
    public LocalDateTime dueTime; // 提醒時間

    public Task(String title, String category, String priority, LocalDateTime dueTime) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.category = category;
        this.priority = priority;
        this.status = "Pending";
        this.dueTime = dueTime;
    }
}

// 2. 控制器：接收 App 的請求
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*") // 允許所有來源連線 (測試用)
public class TaskController {

    // 用一個簡單的 List 暫時當作資料庫
    private List<Task> taskList = new ArrayList<>();

    // 建構子：先塞兩個假資料測試用
    public TaskController() {
        taskList.add(new Task("完成軟工報告", "學校", "High", LocalDateTime.now().plusDays(1)));
        taskList.add(new Task("去全聯買牛奶", "日常", "Low", LocalDateTime.now().plusHours(2)));
    }

    // 取得所有任務 (GET)
    @GetMapping
    public List<Task> getAllTasks() {
        return taskList;
    }

    // 新增任務 (POST)
    @PostMapping
    public Task createTask(@RequestBody Map<String, String> payload) {
        String title = payload.get("title");
        String category = payload.get("category");
        String priority = payload.get("priority");
        // 簡單處理時間，實際專案要用更嚴謹的格式
        LocalDateTime time = LocalDateTime.parse(payload.get("dueTime")); 
        
        Task newTask = new Task(title, category, priority, time);
        taskList.add(newTask);
        return newTask;
    }
}