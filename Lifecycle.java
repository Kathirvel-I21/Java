class MyThread extends Thread{
    public void run(){
        try{
            System.out.println("Thread running....");
            Thread.sleep(2000);
            System.out.println("Thread finished work");
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
public class Lifecycle {
    public static void main(String[] args) throws Exception{
     
    MyThread t = new MyThread();
    System.out.println("State after creation: " + t.getState());
    
    t.start();
    System.out.println("State after start:" + t.getState());

    Thread.sleep(500);
    System.out.println("State during sleep:" + t.getState());

    t.join();
    System.out.println("State after Complition:" + t.getState());

    }
}
