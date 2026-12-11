class Loader{
    private static Loader instance;
    private Loader(){
        System.out.println("Instance created");
    }
    public static synchronized Loader getInstance(){
        if(instance==null){
            instance=new Loader();
        }
        return instance;
    }
}


//Imagine two threads calling getInstance() simultaneously.
//In this case, the synchronized keyword ensures that only one thread can execute the getInstance() method at a time.