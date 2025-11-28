import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ConsolePrinter printer = new ConsolePrinter();
        ConsoleReader reader = new ConsoleReader(new Scanner(System.in), printer);

        Bank bank = new AxisBank();
        BMS bms = new BMS(bank, printer, reader);

        bms.start();

    }
}
