class Loader{
    private static final Loader instance=new Loader();
    private Loader(){
        System.out.println("Loader instance is created during class loading into memory, results in Eager loading");
    }
    public static Loader getInstance(){
        return instance;
    }

}