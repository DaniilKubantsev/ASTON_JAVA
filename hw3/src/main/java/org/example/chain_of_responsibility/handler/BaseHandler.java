package org.example.chain_of_responsibility.handler;

public abstract class BaseHandler implements Handler {

    protected Handler next;

    @Override
    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }

    protected void passToNext(String request) {
        if (next != null) {
            next.handle(request);
        } else {
            System.out.println("Некому обработать заявку");
        }
    }
}
