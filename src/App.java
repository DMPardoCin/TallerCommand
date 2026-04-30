import Command.CheckCommand;
import Command.DepositCommand;
import Command.TransferCommand;
import Command.WithdrawCommand;
import Elements.BankAccount;
import Interfaces.ATM;
import Interfaces.DigitalChannel;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner=new Scanner(System.in);
        BankAccount account=new BankAccount();
        ATM atm=new ATM();
        DigitalChannel digitalChannel=new DigitalChannel();

        //instanciacion de comandos
        DepositCommand deposit=new DepositCommand(account);
        CheckCommand check=new CheckCommand(account);
        TransferCommand transfer=new TransferCommand(account);
        WithdrawCommand withdraw=new WithdrawCommand(account);

        //asignacion de comandos en el slot de ATM
        atm.getSlot().getCommands().add(deposit);
        atm.getSlot().getCommands().add(withdraw);
        atm.getSlot().getCommands().add(check);

        //asignacion de comandos para el canal digital
        digitalChannel.getSlot().getCommands().add(transfer);
        digitalChannel.getSlot().getCommands().add(check);

        boolean exit=false;
        String rta;
        while (!exit) { 
            System.out.println("What interface will you use? \n"+
                "1. ATM\n"+
                "2. Digital Channel"
            );
            rta=scanner.nextLine();
            switch(rta){
                case "1":
                    System.out.println("Welcome to ATM, choose one of the following options: \n"+
                        "1. Deposite\n"+
                        "2. Withdraw\n"+
                        "3. Check balance\n"+
                        "4. Cancel last operation"
                    );
                    rta=scanner.nextLine();
                    switch(rta){
                        case "1":
                            atm.deposit();
                            break;
                        
                        case "2":
                            atm.withdraw();
                            break;
                        case "3":
                            atm.check();
                            break;
                        case "4":
                            atm.cancel();
                            break;
                    }
                    break;


                case "2":
                    System.out.println("Welcome to digital channel, choose one of the following options: \n"+
                        "1. Transfer\n"+
                        "2. Check balance\n"+
                        "3. Cancel last operation"
                    );
                    rta=scanner.nextLine();
                    switch(rta){
                        case "1":
                            digitalChannel.transfer();
                            break;
                        case "2":
                            digitalChannel.check();
                            break;
                        case "3":
                            digitalChannel.cancel();
                            break;
                    }
                    break;

            }
            System.out.println("Do you want to exit? y/n");
            rta=scanner.nextLine();
            if(rta.equals("y")){
                exit=true;
            }

        }
        
    }
}
