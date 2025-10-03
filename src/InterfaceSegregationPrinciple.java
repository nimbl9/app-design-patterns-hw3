interface Printer {
    void print(String content);
}

interface Scanner {
    void scan(String content);
}

interface Fax {
    void fax(String content);
}

class AllInOnePrinter implements Printer, Scanner, Fax {
    @Override
    public void print(String content) {
        System.out.println("========================");
        System.out.println("печатаю: " + content);
    }

    @Override
    public void scan(String content) {
        System.out.println("========================");
        System.out.println("сканирую: " + content);
    }

    @Override
    public void fax(String content) {
        System.out.println("========================");
        System.out.println("отправляю факсом: " + content);
    }
}

class BasicPrinter implements Printer {
    @Override
    public void print(String content) {
        System.out.println("========================");
        System.out.println("печатаю: " + content);
    }
}