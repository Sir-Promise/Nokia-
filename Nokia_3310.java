import java.util.Scanner;
public class Nokia_3310{
    public static void main(String[] args){
    
    mainMenu();

}

public static void mainMenu(){
Scanner scanner = new Scanner(System.in);
      
    System.out.print("""
======== Nokia 3310 Menu ==========

        1. Phone Book
        2. Messages
        3. Chat
        4. Register
        5. Tones
        6. Settings
        7. Call divert
        8. Games
        9. Calculator
        10. Reminder
        11. Clock
        12. Profiles
        13. SIM services3
        """);

    System.out.println("Select an option");
    int phoneBook = scanner.nextInt();

    switch(phoneBook){

    case 1 ->{
        System.out.println("""
        Phone Book
        1. Search
        2. Service Nos. 
        3. Add name
        4. Erase
        5. Edit
        6. Assign tone
        7. Send b’card
        8. Options
        9. Speed dials
        10. Voice tags
        """);
            
            int search = scanner.nextInt();
            switch(search){
            case 1 ->{
            System.out.println("Press and hold for 3 seconds");


            int service = scanner.nextInt();
            switch(service){
            case 2 ->
            System.out.print("No signal");


      
}

}
  
}




    int options = scanner.nextInt();

    
        switch(options){
    
        case 8 ->{
             System.out.print("""
             Options
             1. Type of view
             2. Memory status            """);
}
}
}
    case 2 ->{
        System.out.println("""
        Messages
        1. Write messages
        2. Inbox
        3. Outbox
        4. Picture messages
        5. Templates
        6. Smileys
        7. Message settings
        8. Info service
        9. Voice mailbox number
        10.Service command editor
                """);

        int option7 = scanner.nextInt();
        switch(option7){
        case 7 ->{  
            System.out.print("""
            Message Settings
            1. Set 12
            2. common 
           
        Select 1 or 2 for message settings
            """);

        int messageSettings = scanner.nextInt();
        switch(messageSettings){
        case 1 -> System.out.print("""
        Set 1.2             
            1. Message centre number
            2. Messages sent as
            3. Message validity

            """);

         case 2 -> System.out.print("""
         Set 12            
            1. Delivery reports
            2. Reply via same centre
            3. Character support

           """);
}
}
}
}


    case 3 -> 
    System.out.println("""
    1. Chat
    """);  

        case 4 -> {
        System.out.println("""
        1. Missed calls
        2. Received calls
        3. Dialled numbers
        4. Erase recent call lists
        5. Show call duration
        6. Show call costs
        7. Call cost settings
        8. Prepaid credit
         """);
        int callDuration = scanner.nextInt();

            switch(callDuration){
            case 5 ->{  
            System.out.print("""
            1. Last call duration
            2. All calls’ duration
            3. Received calls’ duration
            4. Dialled calls’ duration
            5. Clear timers
            Select from option 1 - 5 for message settings
            """);


            int showCallCosts = scanner.nextInt();
            switch(showCallCosts){
            case 6 ->{
            System.out.print("""
            1. Last call cost
            2. All calls’ cost
            3. Clear counters
            """);


            int callCostSettings = scanner.nextInt();
            switch(callCostSettings){
            case 7 ->{
            System.out.print("""

            1. Call cost limit
            2. Show costs in
            """);
}
}           
}
}
}           
}   
}



         case 5 -> 
        System.out.println("""
           Tones        
        1. Ringing tone
        2. Ringing volume
        3. Incoming call alert
        4. Composer
        5. Message alert tone
        6. Keypad tones
        7. Warning and game tones
        8. Vibrating alert
        9. Screen saver
         """);  



    case 6 ->{ 
        System.out.println("""
        1. Call settings
        2. Phone settings
        3. Security settings
        4. Restore factory settings
         """);

        int callSettings = scanner.nextInt();
        switch(callSettings){
        case 1 ->{
        System.out.println("""
        
         1. Call settings
            1. Automatic redial
            2. Speed dialling
            3. Call waiting options
            4. Own number sending
            5. Phone line in use
            6. Automatic answer 1
            """);
          
        int phoneSettings = scanner.nextInt(); 
        switch(phoneSettings){
        case 2 ->{
        System.out.println("""
            
         2. Phone settings
            1. Language
            2. Cell info display
            3. Welcome note
            4. Network selection
            5. Lights2
            6. Confirm SIM service actions

            """);

        int securitySettings = scanner.nextInt();
        switch(securitySettings){
        case 3 ->{
        System.out.println("""
         3. Security settings
            1. PIN code request
            2. Call barring service
            3. Fixed dialling
            4. Closed user group
            5. Phone security
            6. Change access codes

            """);
}
}
}
} 
}    
}
}



    case 7 -> 
        System.out.println("""
        1. Call divert
         """);  


    case 8 -> 
        System.out.println("""
        1. Games
         """);  


    case 9 -> 
        System.out.println("""
        1. Calculator
         """);  


    case 10 -> 
        System.out.println("""
        1. Reminders
         """); 


    case 11 -> 
        System.out.println("""
        1. Alarm clock
        2. Clock settings
        3. Date setting
        4. Stopwatch
        5. Countdown timer
        6. Auto update of date and time
         """);  


    case 12 -> 
        System.out.println("""
        1.Profiles 
         """);  


    case 13 -> 
        System.out.println("""
        1. SIM services3
         """);  


    case 14 -> 
        System.out.println("""
        1. Search
         """);  
  

}
}
}
