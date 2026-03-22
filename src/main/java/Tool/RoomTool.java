package Tool;

import Lei.Department;
import Lei.Room;
import MyBatis.DepartmentDao;
import MyBatis.RoomDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Transactional
public class RoomTool {
    @Autowired
    RoomDao roomDao;

    public List<Room> queryAllTool() {
        return roomDao.queryAll();
    }

    public Room queryRoomId(int roomId) {
        return roomDao.queryId(roomId);
    }

    public List<Room> queryNameAndId(String zhi) {
        Pattern pattern = Pattern.compile("^\\d+$");
        Matcher matcher = pattern.matcher(zhi);
        if(matcher.matches()){
            return roomDao.queryIdMoHu(zhi);
        }else {
            return roomDao.queryNameMoHu(zhi);
        }
    }

    public String updateAdd(String[] zhi) {
        if(roomDao.updateAdd(zhi) != 0){
            return "yes";
        }
        return "no";
    }

    public String updateUpdate(String[] zhi, String roomId) {
        if(roomDao.updateUpdate(zhi,roomId) != 0){
            return "yes";
        }
        return "no";
    }

    public String updateDelete(String roomId) {
        if(roomDao.updateDelete(roomId) != 0){
            return "yes";
        }
        return "no";
    }

}
