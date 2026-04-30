package Command;

import Elements.BankAccount;

public class WithdrawCommand implements Command{
    private BankAccount bankAccount;
    private float money;

    public WithdrawCommand(BankAccount bankAccount){
        this.bankAccount=bankAccount;
    }

    @Override
    public void execute() {
        bankAccount.withdraw();
    }

    @Override
    public void cancel() {
        bankAccount.cancelWithdraw();
    }

    
}
