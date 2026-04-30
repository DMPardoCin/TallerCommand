package Command;

import Elements.BankAccount;

public class TransferCommand implements Command{
    private BankAccount bankAccount;

    public TransferCommand(BankAccount bankAccount){
        this.bankAccount=bankAccount;
    }

    @Override
    public void execute() {
        bankAccount.transfer();
    }

    @Override
    public void cancel() {
        bankAccount.cancelTransfer();
    }
}
