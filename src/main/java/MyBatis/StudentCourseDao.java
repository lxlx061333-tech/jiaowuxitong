package MyBatis;

import Lei.StudentCourse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Mapper
@Transactional
public interface StudentCourseDao {
    /**
     * 根据学生id查询所有课程
     * @return
     */
    List<StudentCourse> queryStudentId(int id);

    /**
     * 更具学生id查询成绩等级为gradeLevel的成绩
     * @param studentId
     * @return
     */
    List<StudentCourse> queryStudentIdAnGradeLevel(int studentId,String gradeLevel);

    /**
     *更具学生id和课程编号查询
     * @param studentId
     * @param scheduleId
     * @return
     */
    List<StudentCourse> queryStudentIdAndCourseScheduleName(int studentId,int scheduleId);

    /**
     *
     *
     * 添加
     *
     *
     */
    /**
     * 添加数据
     * @param studentId
     * @param scheduleId
     * @param scoreId
     * @param selectionId
     * @return
     */
    int updateAdd(int studentId, int scheduleId, int scoreId, Integer selectionId);

    /**
     *
     *
     *      删除
     *
     */
    int updateDelete(int studentId, String scheduleId);

}
