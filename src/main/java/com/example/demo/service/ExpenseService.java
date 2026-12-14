package com.example.demo.service;

import com.example.demo.model.Expense;
import com.example.demo.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {
    //Ссылка на репозиторий для работы с БД
    private final ExpenseRepository expenseRepository;

    //Внедряет зависимости
    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    //Блок получения данных
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    //Блок сохранения
    public Expense saveExpense(Expense expense){
        return expenseRepository.save(expense);
    }

    //Блок обновления
    public Expense updateExpense(Long id, Expense updateExpense){
        Expense existing = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Расход с ID " + id + " не найден"));

        existing.setTitle(updateExpense.getTitle());
        existing.setAmount(updateExpense.getAmount());

        return expenseRepository.save(existing);
    }
    //Блок удаления
    public void deleteExpense(Long id) {
        //Проверка существование записи
        if (!expenseRepository.existsById(id)){
            throw new RuntimeException("Расход с ID " + id + " не найден");
        }
        expenseRepository.deleteById(id);
    }
}
