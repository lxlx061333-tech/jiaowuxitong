package Lei;

/**
 * 课程表
 */
public class CourseSchedule {
    private Integer scheduleId;        // 排课ID
    private String courseId;          // 课程编号
    private String courseName;        // 课程名称
    private String teacherId;         // 授课教师
    private Integer departmentId;     // 所属院系
    private String classroom;         // 教室
    private String weekDay;           // 星期
    private String timeSlot;          // 时间段
    private String semester;          // 学期
    private Teacher teacher;          //绑定的老师
    private Department department;    //绑定的院系

    private CourseSelection courseSelection;  //绑定的选课表

    @Override
    public String toString() {
        return "CourseSchedule{" +
                "scheduleId=" + scheduleId +
                ", courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", teacherId='" + teacherId + '\'' +
                ", departmentId=" + departmentId +
                ", classroom='" + classroom + '\'' +
                ", weekDay='" + weekDay + '\'' +
                ", timeSlot='" + timeSlot + '\'' +
                ", semester='" + semester + '\'' +
                ", teacher=" + teacher +
                ", department=" + department +
                ", courseSelection=" + courseSelection +
                '}';
    }

    public Integer getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Integer scheduleId) {
        this.scheduleId = scheduleId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public String getClassroom() {
        return classroom;
    }

    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }

    public String getWeekDay() {
        return weekDay;
    }

    public void setWeekDay(String weekDay) {
        this.weekDay = weekDay;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public CourseSelection getCourseSelection() {
        return courseSelection;
    }

    public void setCourseSelection(CourseSelection courseSelection) {
        this.courseSelection = courseSelection;
    }
}
