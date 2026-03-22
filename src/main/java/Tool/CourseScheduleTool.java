package Tool;

import Lei.CourseSchedule;
import MyBatis.CourseScheduleDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Transactional
public class CourseScheduleTool {
    @Autowired
    CourseScheduleDao courseScheduleDao;

    public List<CourseSchedule> queryAllTool() {
        return courseScheduleDao.queryAll();
    }

    public List<CourseSchedule> queryNameAndIdTool(String zhi) {
        Pattern pattern = Pattern.compile("^[\\w\\d]+$");
        Matcher matcher = pattern.matcher(zhi);
        if (zhi.equals("")) {
            return null;
        } else if (matcher.matches()) {
            if (courseScheduleDao.queryIdMoHu(zhi).size() != 0)
                return courseScheduleDao.queryIdMoHu(zhi);
            return null;
        } else {
            if (courseScheduleDao.queryNameMoHu(zhi).size() != 0)
                return courseScheduleDao.queryNameMoHu(zhi);
            return null;
        }
    }

    public List<CourseSchedule> queryIdAndCourseSelectionStatusMoHu(String zhi) {
        Pattern pattern = Pattern.compile("^[\\w\\d]+$");
        Matcher matcher = pattern.matcher(zhi);
        if (zhi.equals("")) {
            return null;
        }else if(zhi.equals("开放") || zhi.equals("不开放")){
            return courseScheduleDao.queryIdAndCourseSelectionStatusMoHu(zhi);
        } else if (matcher.matches()) {
            if (courseScheduleDao.queryIdMoHu(zhi).size() != 0)
                return courseScheduleDao.queryIdMoHu(zhi);
            return null;
        } else {
            if (courseScheduleDao.queryNameMoHu(zhi).size() != 0)
                return courseScheduleDao.queryNameMoHu(zhi);
            return null;
        }
    }

    public String updateAdd(String[] zhi) {
        if (courseScheduleDao.updateAdd(zhi) != 0) {
            return "yes";
        } else {
            return "no";
        }
    }

    public List<CourseSchedule> queryNotSelectionAll() {
        return  courseScheduleDao.queryNotSelectionAll();
    }

    public List<CourseSchedule> queryNameAndIdAndNotSelectionMoHu(String zhi) {
        return courseScheduleDao.queryNameAndIdAndNotSelectionMoHu(zhi);
    }

    public List<CourseSchedule> queryInSelectionAll() {
        return courseScheduleDao.queryInSelectionAll();
    }

    public CourseSchedule queryScheduleId(int scheduleId) {
        return courseScheduleDao.queryScheduleId(scheduleId);
    }

    public String updateUpdate(String[] zhi, int scheduleId) {
        if(courseScheduleDao.updateUpdate(zhi,scheduleId) != 0)
            return "yes";
        return "no";
    }

    public String updateDelete(int scheduleId) {
        if(courseScheduleDao.updateDelete(scheduleId) != 0)
            return "yes";
        return "no";
    }

    public List<CourseSchedule> queryTeacherId(String teacherId) {
        return courseScheduleDao.queryTeacherId(teacherId);
    }

    public List<CourseSchedule> queryStudentId(int studentId) {
        return courseScheduleDao.queryStudentId(studentId);
    }

    public List<CourseSchedule> queryStudentAndNameAndId(Integer studentId,String zhi) {
        Pattern pattern = Pattern.compile("^[\\w\\d]+$");
        Matcher matcher = pattern.matcher(zhi);
        if (zhi.equals("")) {
            return null;
        }else if (matcher.matches()) {
            if (courseScheduleDao.queryStudentIdAndIdMoHu(studentId,zhi).size() != 0)
                return courseScheduleDao.queryStudentIdAndIdMoHu(studentId,zhi);
            return null;
        } else {
            if (courseScheduleDao.queryStudentAndNameMoHu(studentId,zhi).size() != 0)
                return courseScheduleDao.queryStudentAndNameMoHu(studentId,zhi);
            return null;
        }
    }
}
