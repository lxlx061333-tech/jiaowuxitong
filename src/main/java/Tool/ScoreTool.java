package Tool;

import Lei.Score;
import MyBatis.ScoreDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ScoreTool {
    @Autowired
    ScoreDao scoreDao;

    public List<Score> queryAll() {
        return scoreDao.queryAll();
    }

    public String updateUpdate(String[] zhi, int scoreId) {
        for (int i = 0; i < zhi.length; i++) {
            if(zhi[i].equals(" ")){
                zhi[i] = null;
            }
        }
        if(scoreDao.updateUpdate(zhi,scoreId) != 0){
            return "yes";
        }
        return "no";
    }

    public Score queryScoreId(int scoreId) {
        return scoreDao.queryScoreId(scoreId);
    }

    public List<Score> queryStudentId(String studentId) {
        return scoreDao.queryStudentId(studentId);
    }
}
