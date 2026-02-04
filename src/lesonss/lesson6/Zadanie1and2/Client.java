package lesonss.lesson6.Zadanie1and2;

public class Client extends Human implements Infomation {
    private String bankName;

    public Client(String name, String surname, String bankName) {
        super(name, surname);
        this.bankName = bankName;
    }

    @Override
    public void displayInfo() {

        System.out.printf("Клиент: %s %s, Банк: %s\n", getSurname(), getName(), bankName);
    }

    @Override
    public void printBankName() {

        System.out.println(bankName);
    }
}

