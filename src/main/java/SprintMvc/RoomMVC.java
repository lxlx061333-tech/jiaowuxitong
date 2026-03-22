package SprintMvc;

import Lei.Department;
import Lei.Room;
import Tool.DepartmentTool;
import Tool.RoomTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/Room")
public class RoomMVC {
    @Autowired
    RoomTool roomTool;

    @RequestMapping("/queryAll")
    public List<Room> queryAll(){
        return roomTool.queryAllTool();
    }

    @RequestMapping("/queryRoomId")
    public Room queryRoomId(int roomId){
        return roomTool.queryRoomId(roomId);
    }

    @RequestMapping("/queryNameAndId")
    public List<Room> queryNameAndId(String zhi){
        return roomTool.queryNameAndId(zhi);
    }

    /**
     *
     *
     *          添加
     *
     */
    @RequestMapping("/updateAdd")
    public String updateAdd(String[] zhi){
        try {
            return roomTool.updateAdd(zhi);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     *      修改
     *
     *
     */
    @RequestMapping("/updateUpdate")
    public String updateUpdate(String[] zhi,String departmentId){
        try {
            return roomTool.updateUpdate(zhi,departmentId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }

    /**
     *
     *
     *      删除
     *
     *
     */
    @RequestMapping("/updateDelete")
    public String updateDelete(String departmentId){
        try {
            return roomTool.updateDelete(departmentId);
        }catch (Exception e){
            e.printStackTrace();
            return "no";
        }
    }
}
