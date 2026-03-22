package MyBatis;

import Lei.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Date;
import java.util.List;

@Mapper
@Repository
@Transactional
public interface StudentDao {
    /**
     * 查询所有学生
     * @return
     */
    List<Student> queryAll();

    /**
     * 根据id模糊查询学生
     * @return
     */
    List<Student> queryIdMoHu(int id);

    /**
     * 根据id查询学生
     * @return
     */
    Student queryId(int id);

    /**
     * 根据名字查询学生
     * @param name
     * @return
     */
    List<Student> queryNameMoHu(String name);

    /**
     * 根据名字查询学生
     * @param name
     * @return
     */
    List<Student> queryName(String name);

    /**
     * 根据成绩表中的成绩等级查询学生
     * @param zhi
     * @return
     */
    List<Student> queryGradeLevel(String zhi);

    /**
     * 根据成绩表中的成绩等级查询指定的学生
     * @param zhi
     * @param studentId
     * @return
     */
    List<Student> queryStudentIdGradeLevel(String zhi, Integer studentId);






    /**
     *根据课程表中的课程编号查询学生
     * @return
     */
    List<Student> queryNameAndCourseScheduleName(String name);

    /**
     *
     * 添加
     *
     */

    /**
     * 添加学生
     * @return
     */
    int updateAdd(@Param("zhi") String[] zhi, Date chu,Date ru);

    /**
     *
     *
     *
     * 修改
     *
     *
     *
     */

    int updateUpdate(@Param("zhi") String[] zhi, String studentId);

    /**
     *
     *
     *删除
     *
     *
     */
    int updateDelete(String studentId);

}
