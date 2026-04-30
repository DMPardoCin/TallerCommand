package Command;

import Elements.BankAccount;

public class DepositCommand implements Command{

    private BankAccount bankAccount;
    private float money;

    public DepositCommand(BankAccount bankAccount){
        this.bankAccount=bankAccount;
        
    }

    @Override
    public void execute() {
        bankAccount.deposit();
    }

    @Override
    public void cancel() {
        bankAccount.cancelDeposit();
    }

    
}
