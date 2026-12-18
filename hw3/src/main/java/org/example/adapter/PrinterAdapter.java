package org.example.adapter;

import org.example.adapter.printer.LegacyPrinter;
import org.example.adapter.printer.ModernPrinter;

public class PrinterAdapter implements ModernPrinter {

    private final LegacyPrinter legacyPrinter;

    public PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void printNew() {
        legacyPrinter.printOld();
    }
}
