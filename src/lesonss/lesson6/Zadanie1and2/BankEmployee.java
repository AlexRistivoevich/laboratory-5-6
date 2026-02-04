package lesonss.lesson6.Zadanie1and2;

class BankEmployee extends Human implements Infomation {
    private String bankName;

    public BankEmployee(String name, String surname, String bankName) {
        super(name, surname);
        this.bankName = bankName;
    }

    @Override
    public void displayInfo() {
        System.out.printf(getName(), getSurname(), bankName);
    }

    @Override
    public void printBankName() {
        System.out.println(bankName);
    }
}

