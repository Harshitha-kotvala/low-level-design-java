class Loader {

    private Loader() {}

    private static class LoaderHelper {
        private static final Loader INSTANCE = new Loader();
    }

    public static Loader getInstance() {
        return LoaderHelper.INSTANCE;
    }
}

// Execution flow
// 1. The Loader class is initialized.
// 2. The Holder class is not initialized yet.
// 3. Someone calls Loader.getInstance().
// 4. The method accesses Holder.instance.
// 5. Java initializes Holder and creates the Singleton object.
// 6. All future calls return the same object.
// The JVM guarantees thread-safe class initialization