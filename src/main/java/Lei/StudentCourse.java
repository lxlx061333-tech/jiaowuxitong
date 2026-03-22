package Lei;

import java.util.List;

public class StudentCourse {
    private Integer scId;           // 选课记录ID（数据库主键）

    private String studentId;         // 学号（关联学生表student.student_id）

    private Integer scheduleId;       // 课程ID（关联课程排课表course_schedule.schedule_id）

    private Integer scoreId;          // 成绩ID（关联成绩表score.score_id，唯一约束）

    private String selectionId;         // 排课ID

    private CourseSchedule courseSchedule; //课程实体类

    private Score score; //成绩实体类

    @Override
    public String toString() {
        return "StudentCourse{" +
                "scId=" + scId +
                ", studentId='" + studentId + '\'' +
                ", scheduleId=" + scheduleId +
                ", scoreId=" + scoreId +
                ", selectionId='" + selectionId + '\'' +
                ", courseSchedule=" + courseSchedule +
                ", score=" + score +
                '}';
    }

    public Integer getScId() {
        return scId;
    }

    public void setScId(Integer scId) {
        this.scId = scId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public Integer getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Integer scheduleId) {
        this.scheduleId = scheduleId;
    }

    public Integer getScoreId() {
        return scoreId;
    }

    public void setScoreId(Integer scoreId) {
        this.scoreId = scoreId;
    }

    public String getSelectionId() {
        return selectionId;
    }

    public void setSelectionId(String selectionId) {
        this.selectionId = selectionId;
    }

    public CourseSchedule getCourseSchedule() {
        return courseSchedule;
    }

    public void setCourseSchedule(CourseSchedule courseSchedule) {
        this.courseSchedule = courseSchedule;
    }

    public Score getScore() {
        return score;
    }

    public void setScore(Score score) {
        this.score = score;
    }
}
