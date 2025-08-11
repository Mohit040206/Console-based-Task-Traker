import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class task{
    int id;
    String name;
    String description;
    boolean isCompleted;

    public void addTask(int id, String name, String description) {
        this.id=id;
        this.name=name;
        this.description=description;
    }
    public  void displayTask(){
        System.out.println("Task ID: "+id);
        System.out.println("Task Nmae: "+ name);
        System.out.println("Task Description: "+description);
        System.out.println("iscompleted: "+ isCompleted);
        
    }
}
public class TaskTraker{
     static task t;
    public static  void menu(){
        System.out.println("======Task Traker=========");
        System.out.println("1. Add task");
        System.out.println("2. View task");
        System.out.println("3. Mark Task as Complete");
        System.out.println("4. Delete task");
        System.out.println("5. Exit");
        

    }


    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        List<task> al=new ArrayList<>();
        int opt;
        do{
            menu();
            System.out.println("Enter your choice");
            opt=sc.nextInt();
        
        
        switch (opt) {
            case 1 : 
                System.out.println("Enter task id");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter task name");
                String name=sc.nextLine();
                System.out.println("Enter task Description");
                String des=sc.nextLine();
                t=new task();
                t.addTask(id, name, des);
                al.add(t);
                break;
             
            case 2 :
             for(task tt : al){
                tt.displayTask();
             }
            break;
            case 3 : 
                System.out.println("enter task id");
                int i=sc.nextInt();
                for(task tt:al){
                    if(tt.id==i){
                        tt.isCompleted=true;
                        System.out.println("task marked as completed");
                        break;
                    }
                }
                break;
           
            case 4 :
            System.out.println("enter task id");
              int taskid=sc.nextInt();
              boolean remove=al.removeIf(tt->tt.id==taskid);
              if(remove){
                System.out.println("Task Deleted succussfullt");
              }
              else{
                System.out.println("Task not found");
              }
            break;
            case 5 : System.out.println("EXiting...");
            break;
            
            default : throw new AssertionError();
        }
    }while(opt!=5);
        
        sc.close();
    }
}