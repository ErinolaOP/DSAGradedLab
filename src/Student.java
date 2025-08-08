//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

public class Student {
    private String name;
    private ExamSchedule examSchedule;

    public Student(String name) {
        this.name = name;
        this.examSchedule = new ExamSchedule();
    }

    public String getName() {
        return this.name;
    }

    public ExamSchedule getExamSchedule() {
        return this.examSchedule;
    }
}
