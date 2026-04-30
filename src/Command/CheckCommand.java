package Command;

import Elements.BankAccount;

public class CheckCommand implements Command{

    private BankAccount bankAccount;

    public CheckCommand(BankAccount bankAccount){
        this.bankAccount=bankAccount;
    }

    @Override
    public void execute() {
        bankAccount.check();
    }

    @Override
    public void cancel() {
        
    }

}
