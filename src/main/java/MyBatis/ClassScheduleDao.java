package MyBatis;

import Lei.ClassSchedule;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Mapper
@Repository
@Transactional
public interface ClassScheduleDao {
    /**
     * 查询所有班级
     * @return
     */
    List<ClassSchedule> queryAll();
}
