class Main{
    public static void main(String [] args){
        Loader l=Loader.getInstance();
        Loader l1=Loader.getInstance();
        System.out.println(l);
        System.out.println(l1);
        System.out.println(l==l1);

    }
}