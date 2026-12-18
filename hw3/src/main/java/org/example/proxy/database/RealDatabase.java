package org.example.proxy.database;

public class RealDatabase implements Database{
    @Override
    public String get() {
        return "[DATA]";
    }
}
