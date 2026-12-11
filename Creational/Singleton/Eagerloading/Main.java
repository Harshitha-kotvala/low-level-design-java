class Main{
    public static void main(String [] args){
        Loader l=Loader.getInstance();
        Loader l1=Loader.getInstance();
        // the output of the above two instances will be same as the instance is created only once and the same instance is returned for all the calls to getInstance() method.
    // how it was createed only once in eager loading?
    //in eager loading, the instance is created at the time of class loading into memory, so when we call getInstance() method, it returns the same instance that was created during class loading. Hence, the output of both instances will be same.
        System.out.println(l);
        System.out.println(l1);
    }
}