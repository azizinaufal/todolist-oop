package service;

import entity.Todolist;
import repository.TodolistRepository;

public class TodolistServiceImpl implements TodolistService {

    private TodolistRepository todolistRepository;
    public TodolistServiceImpl(TodolistRepository todolistRepository) {
        this.todolistRepository = todolistRepository;
    }
    @Override
    public void showTodolist() {
        Todolist[] model =  todolistRepository.getAll();
        System.out.println("TODOLIST APP");
        for(int i =0;i< model.length;i++){
            var todo = model[i];
            var no=i+1;
            if(todo!=null){
                System.out.println(no+"."+todo.getTodo()) ;
            }
        }
    }

    @Override
    public void addTodolist(String todo) {
        Todolist todolist = new Todolist(todo);
        todolistRepository.add(todolist);
    }

    @Override
    public void removeTodolist(int number) {
        boolean success = todolistRepository.remove(number);
        if(success){
            System.out.println("Sukes mengahpus todo nomer ke "+number);
        }else{
            System.out.println("Gagal menghapus todo nomer ke "+number);
        }
    }
}
