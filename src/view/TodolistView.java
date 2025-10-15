package view;

import service.TodolistService;
import util.InputUtil;

import java.sql.SQLOutput;

public class TodolistView {
    private TodolistService todolistService;
    public TodolistView(TodolistService todolistService){
        this.todolistService=todolistService;
    }

    public void showTodoList(){
        while(true){
            todolistService.showTodolist();
            System.out.println("MENU");
            System.out.println("1. Tambah Todolist");
            System.out.println("2. Hapus Todolist");
            System.out.println("x. Keluar");
            var input = InputUtil.input("Masukan pilihan Anda");

            if(input.equals("1")){
                addTodolist();
            }else if(input.equals("2")){
                removeTodolist();
            } else if (input.equals("x")) {
                break;
            } else{
                System.out.println("Pilihan tidak valid");
            }
        }
    }

    public void addTodolist(){
        System.out.println("Menambah Todolist");
        String data = InputUtil.input("Masukan Todolist (x jika batal)");

        if(data.equals("x")){

        }else{
            todolistService.addTodolist(data);
        }

    }

    public void removeTodolist(){
        System.out.println("Menghapus Todolist");
        var number = InputUtil.input("Masukan nomer (x jika batal)");
        if(number.equals("x")){

        }else{
            todolistService.removeTodolist(Integer.valueOf(number));
        }
    }


}
