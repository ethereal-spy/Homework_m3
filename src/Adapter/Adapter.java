package Adapter;

public class Adapter implements ModernPrinter {
    private LegacyPrinter legacyPrinter;

    public Adapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    @Override
    public void printNew() {
        this.legacyPrinter.printOld();
    }
}
