package edu.innotech;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println("Hello World");
        Student st = new Student("Vasya");
        st.addGrade(4);
        System.out.println(st);
    }
}
