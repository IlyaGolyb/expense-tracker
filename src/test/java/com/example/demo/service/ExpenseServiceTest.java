package com.example.demo.service;

import com.example.demo.model.Expense;
import com.example.demo.repository.ExpenseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @InjectMocks
    private ExpenseService expenseService;

    @Test
    void updateExpense_shouldUpdateFieldsWhenExpenseExists() {
        Expense existing = new Expense("Кофе", 250.0);
        Expense updatedInput = new Expense("Кофе и булка", 380.0);

        when(expenseRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(expenseRepository.save(any(Expense.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Expense result = expenseService.updateExpense(1L, updatedInput);

        assertEquals("Кофе и булка", result.getTitle());
        assertEquals(380.0, result.getAmount());
        verify(expenseRepository).findById(1L);
        verify(expenseRepository).save(existing);
    }

    @Test
    void updateExpense_shouldThrowWhenExpenseNotFound() {
        Expense updatedInput = new Expense("Обед", 500.0);
        when(expenseRepository.findById(999L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> expenseService.updateExpense(999L, updatedInput)
        );

        assertEquals("Расход с ID 999 не найден", exception.getMessage());
        verify(expenseRepository, never()).save(any());
    }

    @Test
    void deleteExpense_shouldThrowWhenExpenseNotFound() {
        when(expenseRepository.existsById(999L)).thenReturn(false);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> expenseService.deleteExpense(999L)
        );

        assertEquals("Расход с ID 999 не найден", exception.getMessage());
        verify(expenseRepository, never()).deleteById(any());
    }
}