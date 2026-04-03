class CourseExecutor {

    public static void main(String[] args) {

        Course course = new Course();

       boolean added= course.addTechnology("Java");
        added= course.addTechnology("Python");
       added= course.addTechnology("C");
      added =course.addTechnology("C++");
       added= added= course.addTechnology("JavaScript");
        added= course.addTechnology("HTML");
        added= course.addTechnology("CSS");
        added= course.addTechnology("SQL");
        added= course.addTechnology("Spring Boot");
        added= course.addTechnology("React JS");
        added= course.addTechnology("Angular");
        added= course.addTechnology("Node JS");
        added= course.addTechnology("Django");
        added= course.addTechnology("Machine Learning");
        added= course.addTechnology("Data Science");

        course.getTechnologies();
    }
}