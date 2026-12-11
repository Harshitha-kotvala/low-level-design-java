class Loader{
    private static Loader instance;
    private Loader(){}
    public static Loader getInstance(){
        if(instance==null){
            instance=new Loader();
        }
        return instance;
    }

}