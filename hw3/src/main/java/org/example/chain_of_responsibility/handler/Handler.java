package org.example.chain_of_responsibility.handler;

public interface Handler {
    Handler setNext(Handler next);

    void handle(String request);
}
