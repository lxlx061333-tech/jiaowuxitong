package Tool;

import Lei.StudentCourse;
import MyBatis.CourseScheduleDao;
import MyBatis.CourseSelectionDao;
import MyBatis.ScoreDao;
import MyBatis.StudentCourseDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Transactional
public class StudentCourseTool {
    @Autowired
    StudentCourseDao studentCourseDao;

    @Autowired
    ScoreDao scoreDao;

    @Autowired
    CourseSelectionDao courseSelectionDao;

    public List<StudentCourse> queryStudentId(String studentId) {
        if(studentId == null)
            return null;
        return studentCourseDao.queryStudentId(Integer.valueOf(studentId));
    }

    public String updateAdd(int studentId, String courseId, int scheduleId) {
        if(scoreDao.updateAdd(studentId,courseId) != 0){
            int scoreId = scoreDao.queryCourseIdAndStudentId(studentId,courseId).getScoreId();
            Integer selectionId = courseSelectionDao.queryScheduleId(scheduleId).getSelectionId();
            if(studentCourseDao.updateAdd(studentId,scheduleId,scoreId,selectionId) != 0){
                return "yes";
            }
        }
        return "no";
    }

    public String updateDelete(Integer studentId, String courseId) {
        if(scoreDao.updateDelete(studentId,courseId) != 0){
            return "yes";
        }
        return "no";
    }
}
