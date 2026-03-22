package Lei;

import java.util.Date;
import java.util.List;

public class Student {
    private String studentId;  //学号
    private String name;      //名字

    private String gender;   //性别

    private Date birthDate;  //出生日期

    private String phone;    //手机号

    private String email;    //邮箱

    private String classId;  //班级id

    private String majorId;  //专业id

    private Date enrollmentDate; //入学年份

    private String grade;  //年级

    private String departmentId; // 院系id

    // 关联实体（可选）
    private ClassSchedule classInfo;   //班级实体

    private Major majorInfo;    //专业实体

    private Department department;    //所属院系实体
    private List<StudentCourse> studentCourse;   //课程和成绩表的中间表

    private User user;           //学生对应的账号和密码

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", birthDate=" + birthDate +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", classId='" + classId + '\'' +
                ", majorId='" + majorId + '\'' +
                ", enrollmentDate=" + enrollmentDate +
                ", grade='" + grade + '\'' +
                ", departmentId='" + departmentId + '\'' +
                ", classInfo=" + classInfo +
                ", majorInfo=" + majorInfo +
                ", department=" + department +
                ", studentCourse=" + studentCourse +
                ", user=" + user +
                '}';
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getClassId() {
        return classId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public String getMajorId() {
        return majorId;
    }

    public void setMajorId(String majorId) {
        this.majorId = majorId;
    }

    public Date getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(Date enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public ClassSchedule getClassInfo() {
        return classInfo;
    }

    public void setClassInfo(ClassSchedule classInfo) {
        this.classInfo = classInfo;
    }

    public Major getMajorInfo() {
        return majorInfo;
    }

    public void setMajorInfo(Major majorInfo) {
        this.majorInfo = majorInfo;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public List<StudentCourse> getStudentCourse() {
        return studentCourse;
    }

    public void setStudentCourse(List<StudentCourse> studentCourse) {
        this.studentCourse = studentCourse;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
