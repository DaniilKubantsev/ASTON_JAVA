package org.example.chain_of_responsibility.handler;

public class Engineer extends BaseHandler{

    @Override
    public void handle(String request) {
        if (request.equals("internet error")) {
            System.out.println("Инженер: Исправил проблему с интернетом");
        } else {
            passToNext(request);
        }
    }
}
