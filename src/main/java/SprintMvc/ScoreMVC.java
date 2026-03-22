package SprintMvc;

import Lei.Score;
import Lei.StudentCourse;
import Tool.ScoreTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@ResponseBody
@CrossOrigin(origins = "*")
@RequestMapping("/Score")
public class ScoreMVC {
    @Autowired
    ScoreTool scoreTool;
    @RequestMapping("/queryAll")
    public List<Score> queryAll(){
        return scoreTool.queryAll();
    }

    @RequestMapping("/queryScoreId")
    public Score queryScoreId(int scoreId){
        return scoreTool.queryScoreId(scoreId);
    }

    @RequestMapping("/queryStudentId")
    public List<Score> queryStudentId(String studentId){
        return scoreTool.queryStudentId(studentId);
    }

    /**
     *
     *
     * 更新
     *
     *
     */
    @RequestMapping("/updateUpdate")
    public String updateUpdate(String[] zhi,int scoreId){
        return scoreTool.updateUpdate(zhi,scoreId);
    }

}
