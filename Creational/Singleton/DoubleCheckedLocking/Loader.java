class Loader{
    private static volatile Loader instance;
    private Loader(){}
    public static Loader getInstance(){
        if(instance==null){
            synchronized(Loader.class){
                if(instance==null){
                    instance=new Loader();
                }
            }
        }
        return instance;
    }
}

//In this implementation, we first check if the instance is null without acquiring the lock. 
// If it is null, we acquire the lock and check again if the instance is still null before creating a new instance.
//  This ensures that only one instance of the Loader class is created, even in a multi-threaded environment. 
// The volatile keyword ensures that changes to the instance variable are visible to all threads.