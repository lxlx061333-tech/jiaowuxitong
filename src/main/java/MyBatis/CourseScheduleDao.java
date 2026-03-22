package MyBatis;

import Lei.CourseSchedule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Mapper
@Repository
@Transactional
public interface CourseScheduleDao {
    /**
     * 查询课程表中的所有信息
     * @return
     */
    List<CourseSchedule> queryAll();

    /**
     * 根据课程编号模糊查询课程
     * @param CourseId
     * @return
     */
    List<CourseSchedule> queryIdMoHu(String CourseId);

    /**
     * 根据课程编号和课程模糊查询课程
     * @param status
     * @return
     */
    List<CourseSchedule> queryIdAndCourseSelectionStatusMoHu(String status);

    /**
     * 根据老师id查询所有课程
     * @param teacherId
     * @return
     */
    List<CourseSchedule> queryTeacherId(String teacherId);


    /**
     * 根据课程排课id查询课程
     * @param ScheduleId
     * @return
     */
    CourseSchedule queryScheduleId(String ScheduleId);

    /**
     *查询选课表中没有的课程
     * @return
     */
    List<CourseSchedule> queryNotSelectionAll();

    /**
     * 根据名字模糊查询课程
     * @param name
     * @return
     */
    List<CourseSchedule> queryNameMoHu(String name);

    /**
     * 根据名字查询
     * @param name
     * @return
     */
    CourseSchedule queryName(String name);

    /**
     *根据排课id查询
     * @param id
     * @return
     */
    CourseSchedule queryScheduleId(int id);

    /**
     * 查询所有课程表中的选课表
     * @return
     */
    List<CourseSchedule> queryInSelectionAll();


    /**
     * 模糊查询不在课程表里的课程
     * @param zhi
     * @return
     */
    List<CourseSchedule> queryNameAndIdAndNotSelectionMoHu(String zhi);

    /**
     * 根据学号查询学生的课程
     * @param studentId
     * @return
     */
    List<CourseSchedule> queryStudentId(int studentId);

    /**
     * 根据学生学号模糊查询课程
     * @param studentId
     * @return
     */
    List<CourseSchedule> queryStudentAndNameMoHu(int studentId, String zhi);

    List<CourseSchedule> queryStudentIdAndIdMoHu(int studentId,String zhi);

    /**
     *
     *
     * 添加操作
     *
     *
     */


    /**
     * 添加课程
     * @param zhi
     * @return
     */
    int updateAdd(@Param("zhi") String[] zhi);

    /**
     *
     *
     * 修改操作
     *
     *
     */

    /**
     * 修改信息
     *
     * @param zhi
     * @param scheduleId
     * @return
     */
    int updateUpdate(String[] zhi, int scheduleId);

    /**
     *
     *
     * 删除
     *
     *
     */


    /**
     * 根据scheduleId删除课程
     * @param scheduleId
     * @return
     */
    int updateDelete(int scheduleId);

}
