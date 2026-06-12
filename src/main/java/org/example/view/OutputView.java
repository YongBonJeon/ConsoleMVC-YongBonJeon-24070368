package org.example.view;

import org.example.model.Task;
import java.util.List;

public class OutputView {
    public void showMenu() {
        System.out.println("\n=== 할일 관리 ===");
        System.out.println("1. 목록 보기");
        System.out.println("2. 추가");
        System.out.println("3. 완료 처리");
        System.out.println("4. 삭제");
        System.out.println("0. 종료");
    }

    public void showTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("할일이 없습니다.");
            return;
        }
        tasks.forEach(t -> System.out.println("  " + t));
    }

    public void showSuccess(String message) {
        System.out.println("[OK] " + message);
    }

    public void showError(String message) {
        System.out.println("[오류] " + message);
    }
}
