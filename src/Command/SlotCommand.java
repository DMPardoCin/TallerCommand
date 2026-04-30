package Command;

import java.util.ArrayList;
import java.util.List;

public class SlotCommand {
    private List<Command> commands;

    public List<Command> getCommands() {
        return commands;
    }

    public SlotCommand(){
        this.commands=new ArrayList<>();
    }

    
}
