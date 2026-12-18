package org.example.proxy;

import org.example.proxy.database.Database;
import org.example.proxy.database.ProxyDatabase;
import org.example.proxy.database.RealDatabase;

public class Main {

    public static void main(String[] args) {
        Database realDB = new RealDatabase();

        Database proxyDB = new ProxyDatabase(realDB);

        System.out.println(proxyDB.get());
    }
}
