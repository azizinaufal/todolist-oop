package service;

import entity.Todolist;

public interface TodolistService {
    void showTodolist();
    void addTodolist(String todo);
    void removeTodolist(int number);
}
