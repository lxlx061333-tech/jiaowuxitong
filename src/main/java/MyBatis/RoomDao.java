package MyBatis;

import Lei.Department;
import Lei.Room;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Mapper
@Repository
@Transactional
public interface RoomDao {
    /**
     * 根据RoomId查询院系表
     * @param id
     * @return
     */
    Room queryId(int id);

    /**
     * 查询所有院系
     * @return
     */
    List<Room> queryAll();

    /**
     * 根据id模糊查询
     * @param zhi
     */
    List<Room> queryIdMoHu(String zhi);

    /**
     * 根据名字模糊查询
     * @param zhi
     * @return
     */
    List<Room> queryNameMoHu(String zhi);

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
     * @param roomId
     * @return
     */
    int updateUpdate(@Param("zhi") String[] zhi, String roomId);

    /**
     *
     *
     *      删除
     *
     *
     */
    int updateDelete(String roomId);

}
