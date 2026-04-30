package Interfaces;

import Command.Command;
import Command.DepositCommand;
import Command.SlotCommand;
import Command.WithdrawCommand;
import java.util.Stack;

public class ATM {
    private SlotCommand slot;
    private Stack<Command>history;

    public ATM(){
        this.history=new Stack<>();
        this.slot=new SlotCommand();
    }

    public void deposit(){
        slot.getCommands().get(0).execute();
    }

    public void withdraw(){
        slot.getCommands().get(1).execute();
    }

    public void check(){
        slot.getCommands().get(2).execute();
    }

    public void cancel(){
        Command command;
        command=history.peek();
        if(command instanceof DepositCommand){
            slot.getCommands().get(0).cancel();
            history.pop();
        }
        else if(command instanceof WithdrawCommand){
            slot.getCommands().get(1).cancel();
            history.pop();

        }
        
    }

    public SlotCommand getSlot() {
        return slot;
    }

    public void setSlot(SlotCommand slot) {
        this.slot = slot;
    }

   
    
}
