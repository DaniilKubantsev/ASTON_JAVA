package org.example.chain_of_responsibility;


import org.example.chain_of_responsibility.handler.Director;
import org.example.chain_of_responsibility.handler.Engineer;
import org.example.chain_of_responsibility.handler.Handler;
import org.example.chain_of_responsibility.handler.Operator;

public class Main {

    public static void main(String[] args) {
        Handler operator = new Operator();
        Handler engineer = new Engineer();
        Handler director = new Director();

        operator.setNext(engineer).setNext(director);

        operator.handle("restore password");
        System.out.println();
        operator.handle("internet error");
        System.out.println();
        operator.handle("complaint");
        System.out.println();
        operator.handle("unknown");
    }
}
