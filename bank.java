class Bank {
    private String head;
    private String branch;

    public Bank(String head, String branch) {
        this.head = head;
        this.branch = branch;
    }

    public void details() {
        System.out.println("Head: " + head);
        System.out.println("Branch: " + branch);
    }
}

class BOfA extends Bank {

    public BOfA(String head, String branch) {
        super(head, branch);  
    }

    public void details() {
        super.details();       
        System.out.println("Bank: Bank of America");
    }
}

public class MyProgram {
    public static void main(String[] args) {
        BOfA bank = new BOfA("Charlotte HQ", "Atascosa Branch");
        bank.details();
    }
}
