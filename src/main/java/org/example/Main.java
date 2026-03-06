package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Wrapper<String> w = new Wrapper<>("Привет");
        w.isEmpty();
        Wrapper<String> w2 = new Wrapper<>();
        w2.isEmpty();
    }
}
