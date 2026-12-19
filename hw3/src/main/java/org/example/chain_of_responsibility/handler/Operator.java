package org.example.chain_of_responsibility.handler;

public final class Operator extends BaseHandler {

    @Override
    public void handle(String request) {
        if (request.equals("restore password")) {
            System.out.println("Оператор: Помог с восстановлением пароля");
        } else {
            passToNext(request);
        }
    }
}
