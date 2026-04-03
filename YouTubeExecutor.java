class YouTubeExecutor {

    public static void main(String[] args) {

        YouTube ref = new YouTube();

        boolean added = ref.addVideoTitle("Java Tutorial for Beginners");
        System.out.println(added);

        added = ref.addVideoTitle("Python Full Course");
        System.out.println(added);

        added = ref.addVideoTitle("HTML & CSS Basics");
        System.out.println(added);

        added = ref.addVideoTitle("JavaScript Crash Course");
        System.out.println(added);

        added = ref.addVideoTitle("React JS Tutorial");
        System.out.println(added);

        added = ref.addVideoTitle("Spring Boot Tutorial");
        System.out.println(added);

        added = ref.addVideoTitle("Data Structures in Java");
        System.out.println(added);

        added = ref.addVideoTitle("SQL for Beginners");
        System.out.println(added);

        added = ref.addVideoTitle("Machine Learning Basics");
        System.out.println(added);

        added = ref.addVideoTitle("Artificial Intelligence Intro");
        System.out.println(added);

        added = ref.addVideoTitle("Git and GitHub Tutorial");
        System.out.println(added);

        added = ref.addVideoTitle("Docker Basics");
        System.out.println(added);

        added = ref.addVideoTitle("Kubernetes Intro");
        System.out.println(added);

        added = ref.addVideoTitle("Android App Development");
        System.out.println(added);

        added = ref.addVideoTitle("Interview Preparation Tips");
        System.out.println(added);

        ref.getVideoTitles();
    }
}