package MyBatis;

import Lei.Department;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Mapper
@Transactional
public interface DepartmentDao {
    /**
     * 根据id查询院系表
     * @param id
     * @return
     */
    Department queryId(int id);

    /**
     * 查询所有院系
     * @return
     */
    List<Department> queryAll();

    /**
     * 根据id模糊查询
     * @param zhi
     */
    List<Department> queryIdMoHu(String zhi);

    /**
     * 根据名字模糊查询
     * @param zhi
     * @return
     */
    List<Department> queryNameMoHu(String zhi);

    /**
     *
     *
     *    添加
     *
     *
     *
     */
    /**
     * 添加院系
     * @param zhi
     * @return
     */
    int updateAdd(@Param("zhi") String[] zhi);

    /**
     *
     *
     *    添加
     *
     *
     *
     */
    /**
     * 根据departmentId修改值
     * @param zhi
     * @param departmentId
     * @return
     */
    int updateUpdate(@Param("zhi") String[] zhi, String departmentId);

    /**
     *
     *
     *      删除
     *
     *
     */
    int updateDelete(String departmentId);

}
