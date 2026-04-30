package Interfaces;

import Command.SlotCommand;

public class DigitalChannel {
    private SlotCommand slot;

    public DigitalChannel() {
        this.slot=new SlotCommand();
    }

    public void transfer(){
        slot.getCommands().get(0).execute();
    }

    public void check(){
        slot.getCommands().get(1).execute();
    }
    public void cancel(){
        //digital chanel no necesita una pila ya que lo unico que se puede cancelar son trasferencias
        slot.getCommands().get(0).cancel();
    }
    public SlotCommand getSlot() {
        return slot;
    }

    public void setSlot(SlotCommand slot) {
        this.slot = slot;
    }

   
}
