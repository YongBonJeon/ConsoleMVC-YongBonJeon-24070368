package org.example.controller;

import org.example.model.Task;
import org.example.model.TaskRepository;
import org.example.view.InputView;
import org.example.view.OutputView;
import java.util.List;

public class TaskController {
    private final TaskRepository repository;
    private final InputView inputView;
    private final OutputView outputView;

    public TaskController(TaskRepository repository, InputView inputView, OutputView outputView) {
        this.repository = repository;
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        while (true) {
            outputView.showMenu();
            String command = inputView.readCommand();

            switch (command) {
                case "1" -> listTasks();
                case "2" -> addTask();
                case "3" -> completeTask();
                case "4" -> deleteTask();
                case "0" -> { outputView.showSuccess("종료합니다."); return; }
                default -> outputView.showError("알 수 없는 명령입니다: " + command);
            }
        }
    }

    private void listTasks() {
        List<Task> tasks = repository.findAll();
        outputView.showTasks(tasks);
    }

    private void addTask() {
        String title = inputView.readTitle();
        if (title.isBlank()) {
            outputView.showError("제목을 입력해주세요.");
            return;
        }
        Task task = repository.save(title);
        outputView.showSuccess("추가됨: " + task);
    }

    private void completeTask() {
        int id = inputView.readId();
        if (repository.complete(id)) {
            outputView.showSuccess("완료 처리됨: " + id);
        } else {
            outputView.showError("해당 번호를 찾을 수 없습니다: " + id);
        }
    }

    private void deleteTask() {
        int id = inputView.readId();
        if (repository.delete(id)) {
            outputView.showSuccess("삭제됨: " + id);
        } else {
            outputView.showError("해당 번호를 찾을 수 없습니다: " + id);
        }
    }
}
