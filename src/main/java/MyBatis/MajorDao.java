package MyBatis;

import Lei.Major;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Mapper
@Repository
@Transactional
public interface MajorDao {
    /**
     *查询所有专业
     * @return
     */
    List<Major> queryAll();

    /**
     * 根据id模糊查询专业表
     * @param id
     * @return
     */
    List<Major> queryIdMoHu(String id);

    /**
     * 根据专业名模糊查询
     * @param name
     * @return
     */
    List<Major> queryNameMoHu(String name);

    /**
     * 根据id查询专业
     * @param majorId
     * @return
     */
    Major queryMajorId(String majorId);


    /**
     *
     *
     *          添加
     *
     */
    int updateAdd(@Param("zhi") String[] zhi);

    /**
     *
     *
     *          修改
     *
     *
     */
    int updateUpdate(@Param("zhi") String[] zhi, String majorId);

    /**
     *
     *
     *
     *          删除
     *
     *
     *
     */
    int updateDelete(String majorId);
}
