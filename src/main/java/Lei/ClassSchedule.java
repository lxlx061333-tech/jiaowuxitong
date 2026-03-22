package Lei;

public class ClassSchedule {

    private String classId;

    private String className;

    private String departmentId;

    @Override
    public String toString() {
        return "Class{" +
                "classId='" + classId + '\'' +
                ", className='" + className + '\'' +
                ", departmentId='" + departmentId + '\'' +
                '}';
    }

    public String getClassId() {
        return classId;
    }


    public void setClassId(String classId) {
        this.classId = classId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }
}
