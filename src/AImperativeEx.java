public class AImperativeEx {
    public static void main(String[] args) {
         Thread thread1 = Thread.currentThread();
        thread1.setName("Log1");
        System.out.println(thread1.getThreadGroup().getName());
        System.out.println(thread1.getName());

    }
}
