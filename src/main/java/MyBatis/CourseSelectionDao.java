package MyBatis;

import Lei.CourseSelection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Mapper
@Repository
@Transactional
public interface CourseSelectionDao {
    /**
     *查询所有选课表
     * @return
     */
    List<CourseSelection> queryAll();

    /**
     * 根据课程表中的排课id查询
     * @return
     */
    CourseSelection queryScheduleId(int id);

    /**
     * 根据新值修改旧值
     * @param zhi
     * @return
     */
    int updateUpdate(@Param("zhi")String[] zhi, Date startTime, Date endTime);

    int queryAdd(@Param("zhi") String[] zhi);

    int updateDelete(int scheduleId);

}
