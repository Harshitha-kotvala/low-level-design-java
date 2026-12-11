class Main{
    public static void main(String [] args){
        Loader l=Loader.getInstance();
        Loader l1=Loader.getInstance();
        // the output of the above two instances will be same as the instance is created only once and the same instance is returned for all the calls to getInstance() method.
        System.out.println(l);
        System.out.println(l1);

    }
}
