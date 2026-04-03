class MovieExecutor {

    public static void main(String[] args) {

        Movie mv = new Movie();

       boolean added= mv.addCast("Actor 1");
        added= mv.addCast("Actor 2");
        added= mv.addCast("Actor 3");
        added= mv.addCast("Actor 4");
        added= mv.addCast("Actor 5");
        added= mv.addCast("Actor 6");
        added= mv.addCast("Actor 7");
        added= mv.addCast("Actor 8");
        added= mv.addCast("Actor 9");

        mv.getCasts();
    }
}