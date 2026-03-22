package MyBatis;

import Lei.Teacher;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Mapper
@Transactional
public interface TeacherDao {


    /**
     * 查询所有老师
     * @return
     */
    List<Teacher> queryAll();

    /**
     * 根据id模糊查询老师
     * @param id
     * @return
     */
    List<Teacher> queryIdMoHu(String id);

    /**
     * 根据id查询老师
     * @param teacherId
     * @return
     */
    Teacher queryTeacherId(String teacherId);

    /**
     * 根据名字模糊查询老师
     * @param name
     * @return
     */
    List<Teacher> queryNameMoHu(String name);

    /**
     * 根据名字查询老师
     * @param name
     * @return
     */
    Teacher queryName(String name);

    //                --------------------------------------------------------

    /**
     * 添加老师
     * @param zhi
     * @return
     */
    int updateAdd(@Param("zhi") String[] zhi);


    /**
     *
     *
     *
     * 修改操作
     *
     *
     *
     */

    /**
     * 根据老师的id修改老师信息
     * @param zhi
     * @param teacherId
     * @return
     */
    int updateUpdate(@Param("zhi")String[] zhi, String teacherId);

    /**
     *
     *
     *删除
     *
     *
     */

    /**
     * 根据教师id删除
     * @param teacherId
     * @return
     */
    int updateDelete(String teacherId);

}
