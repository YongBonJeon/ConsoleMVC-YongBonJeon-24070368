package org.example;

import org.example.controller.TaskController;
import org.example.model.InMemoryTaskRepository;
import org.example.model.TaskRepository;
import org.example.view.InputView;
import org.example.view.OutputView;

public class Application {
    public static void main(String[] args) {
        TaskRepository repository = new InMemoryTaskRepository();
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        TaskController controller = new TaskController(repository, inputView, outputView);
        controller.run();
    }
}
