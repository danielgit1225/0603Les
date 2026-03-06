package org.example;

public class Wrapper <T> {
    T word;

    public void isEmpty(){
        if (word == null){
            System.out.println(false);
        } else {
            System.out.println(true);
        }
    }

    public Wrapper(T word) {
        this.word = word;
    }

    public T getWord() {
        return word;
    }

    public void setWord(T word) {
        this.word = word;
    }

    public Wrapper() {

    }

}
