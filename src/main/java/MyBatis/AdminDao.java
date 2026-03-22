package MyBatis;

import Lei.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Mapper
@Transactional
@Repository
public interface AdminDao {
    /**
     *根据adminId查询管理员
     * @param adminId
     * @return
     */
    Admin queryAdminId(String adminId);

    /**
     *
     *
     *      修改
     *
     *
     */

    /**
     * 根据用户名修改密码
     * @param name
     * @param adminId
     * @return
     */
    int updateUpdate(String name, String adminId);
}
