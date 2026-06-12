package org.example.controller;

import org.example.model.InMemoryTaskRepository;
import org.example.model.TaskRepository;
import org.example.view.InputView;
import org.example.view.OutputView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskControllerTest {
    private TaskRepository repository;
    private InputView inputView;
    private OutputView outputView;
    private TaskController controller;

    @BeforeEach
    void setUp() {
        repository = new InMemoryTaskRepository();
        inputView = mock(InputView.class);
        outputView = mock(OutputView.class);
        controller = new TaskController(repository, inputView, outputView);
    }

    @Test
    void addTask_shouldSaveAndShowSuccess() {
        when(inputView.readCommand()).thenReturn("2", "0");
        when(inputView.readTitle()).thenReturn("테스트 할일");

        controller.run();

        assertEquals(1, repository.findAll().size());
        verify(outputView, atLeastOnce()).showSuccess(contains("테스트 할일"));
    }

    @Test
    void completeTask_shouldMarkDoneAndShowSuccess() {
        repository.save("할일");
        when(inputView.readCommand()).thenReturn("3", "0");
        when(inputView.readId()).thenReturn(1);

        controller.run();

        assertTrue(repository.findById(1).get().isDone());
        verify(outputView).showSuccess(contains("1"));
    }

    @Test
    void deleteTask_withUnknownId_shouldShowError() {
        when(inputView.readCommand()).thenReturn("4", "0");
        when(inputView.readId()).thenReturn(99);

        controller.run();

        verify(outputView).showError(contains("99"));
    }
}
