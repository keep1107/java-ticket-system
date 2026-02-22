import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class TicketSystem{

    public static void main(String[] arge){
        int tickets = 100;
        int  people = 200;

      HandleTicket ht =new HandleTicket(tickets);
      ExecutorService pool =Excutors.newFixedThreadPool(people)
      long start =System.nanoTime();

     CyclicBarrier barrier = new  CyclicBarrier(people,()->{
      long end =System.nanoTime();
      System.out.println("△△△△△△Result△△△△△△");
      System.out.println("Total tickets ："+tickets);
      System.out.println("Success          ："+ht.getSuccess());
      System.out.println("Fail                  ："+ht.getFail());
      System.out.println("Remaining    ："+ht.getRemaining());
      System.out.println("Time(ms)       ："+(end-start)/1000000));
      } );

      for(int i=1;i<=people;i++){
          pool.submit(()->{
               String name="buyer-"+i;
          try{
               ht.buy(name);
               barrier.await();
               }catch(InterruptedException e){}
               
              }
          });
} 
       pool.shutdown();




   }
}

 class HandleTicket{
   private int tickets;
   private final ReentrantLock lock =new ReentrantLock();
   private final AtomicInteger success = new AtomicInteger(0);
   private final AtomicInteger fail = new AtomicInteger(0);
   public HandleTicket(int tickets){
      this.tickets=tickets;
   }
 private boolean buy(String name){
   
     lock.lock;
  try{
         if(tickets<=0){
         fail.incrementAndGet(); 
         return false;
          }
          stop(2000);
         tickets--;
         success.incrementAndGet();
         return true;
       }finally{
           lock.unlock;
         }
    }
private int getRemaining(){return tickets;}
private int getSuccess(){return success.get();}
private int getFail(){return fail.get();}

private void stop(int ms){
     try{
          sleep(ms)
       }catch(InterruptedException e){ }
        
      }//有改到嗎？










}