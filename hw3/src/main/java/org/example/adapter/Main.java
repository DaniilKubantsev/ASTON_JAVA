package org.example.adapter;

import org.example.adapter.printer.LegacyPrinter;
import org.example.adapter.printer.ModernPrinter;

public class Main {

    public static void main(String[] args) {
        LegacyPrinter legacyPrinter = new LegacyPrinter();

        ModernPrinter modernPrinter = new PrinterAdapter(legacyPrinter);

        modernPrinter.printNew();
    }
}
