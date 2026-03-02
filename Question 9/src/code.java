public interface code {
    public void evaluate(Submission sub) {

        Rubric rubric = new Rubric();

    int code = grader.grade(sub, rubric);
        System.out.println("CodeScore=" + code);
    
}}
