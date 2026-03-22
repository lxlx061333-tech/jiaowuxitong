package MyBatis;

import Lei.Score;
import Lei.StudentCourse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Mapper
@Transactional
public interface ScoreDao {
    /**
     * 查询所有的成绩表
     * @return
     */
    List<Score> queryAll();

    /**
     * 根据学生学号查询成绩
     * @param id
     * @return
     */
    List<Score> queryStudentId(String id);

    /**
     * 根据成绩id查询
     * @param id
     * @return
     */
    Score queryScoreId(int id);

    /**
     * 根据课程编号查询成绩
     * @param courseId
     * @return
     */
    Score queryCourseId(String courseId);

    /**
     * 根据课程编号和学生学号查询成绩
     * @param studentId
     * @param courseId
     * @return
     */
    Score queryCourseIdAndStudentId(int studentId, String courseId);




    /**
     *
     *
     *更新
     *
     *
     */

    /**
     * 根据scoreId修改成绩
     * @param zhi
     * @param scoreId
     * @return
     */
    int updateUpdate(String[] zhi, int scoreId);

    /**
     *
     *
     *
     *      添加
     *
     *
     *
     */
    /**
     * 添加成绩
     * @param studentId
     * @param courseId
     * @return
     */
    int updateAdd(int studentId, String courseId);

    /**
     * 根据课程编号和学号删除成绩
     * @param studentId
     * @param courseId
     * @return
     */
    Integer updateDelete(Integer studentId, String courseId);
}
