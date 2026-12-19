package org.example.chain_of_responsibility.handler;

public class Director extends BaseHandler {
    @Override
    public void handle(String request) {
        if (request.equals("complaint")) {
            System.out.println("Директор: Рассмотрел жалобу");
        } else {
            passToNext(request);
        }
    }
}
