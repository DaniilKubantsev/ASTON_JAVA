package org.example.proxy.database;

public class ProxyDatabase implements Database{
    private final Database readDB;

    public ProxyDatabase(Database readDB) {
        this.readDB = readDB;
    }

    @Override
    public String get() {
        System.out.println("Проверка прав доступа...");

        System.out.println("Доступ разрешен");

        return readDB.get();
    }
}
