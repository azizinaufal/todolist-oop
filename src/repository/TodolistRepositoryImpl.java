package repository;

import entity.Todolist;

public class TodolistRepositoryImpl implements TodolistRepository{
    private Todolist[] data = new Todolist[10];
    @Override
    public Todolist[] getAll() {
        return data;
    }
    public boolean isFull(){
        var isFull = true;
        for(var todo:data){
            if(todo==null){
                isFull=false;
                break;
            }
        }
        return isFull;
    }

    public void resizeIfFull(){
        if(isFull()){
            var temp =data;
            data = new Todolist[data.length*2];
            for(int i = 0;i< data.length;i++){
                data[i]=temp[i];
            }
        }
    }

    @Override
    public void add(Todolist todolist) {
        resizeIfFull();
        for(int i =0;i< data.length;i++){
            if(data[i]==null){
                data[i]=todolist;
                break;
            }
        }

    }

    @Override
    public boolean remove(int number) {
        if((number-1)>= data.length || number<1) {
            return false;
        }else if(data[number-1]==null){
            return false;
        }else{
            for(int i =number-1; i< data.length;i++){
                if(i==data.length-1){
                    data[i]=null;
                }else{
                    data[i]=data[i+1];
                }
            }
        }
        return true;
    }
}
