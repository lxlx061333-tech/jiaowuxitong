package MyBatis;

import Lei.User;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Mapper
@Transactional
public interface UserDao {
    /**
     * 查询所有信息
     * @return
     */
    List<User> queryAll();

    /**
     * 根据ReferenceId查询用户表
     * @param referenceId
     * @return
     */
    User queryReferenceId(String referenceId);

    /**
     * 根据账号查找
     * @param username
     * @return
     */
    User queryUsername(String username);



    /**
     *
     *
     *
     *
     * 添加
     *
     *
     * @return
     */
    /**
     * 添加学生账号
     * @param username
     * @param password
     * @param studentId
     * @return
     */
    int updateStudentAdd(String username, String password, String studentId);

    /**
     * 添加老师的账号
     * @param username
     * @param password
     * @param teacherId
     * @return
     */
    int updateTeacherAdd(String username, String password, String teacherId);


    /**
     *
     *
     *
     *     修改
     *
     *
     */

    /**
     * 修改学生的账号和密码
     * @param username
     * @param password
     * @param studentId
     * @return
     */
    int updateStudentUpdate(String username, String password, String studentId);

    /**
     * 修改老师的账号和密码
     * @param username
     * @param password
     * @param teacherId
     * @return
     */
    int updateTeacherUpdate(String username, String password, String teacherId);

    /**
     * 修改管理员的密码
     * @param username
     * @param password
     * @param adminId
     * @return
     */
    int updateAdminUpdate(String username, String password, String adminId);
}
