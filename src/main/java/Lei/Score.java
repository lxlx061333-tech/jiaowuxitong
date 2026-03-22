package Lei;

public class Score {
        private Integer scoreId;   //成绩id
        private String studentId;  //学生id
        private String courseId;   //课程id
        private String midtermGrade; //期中成绩
        private String finalGrade;  //期末成绩
        private String gradeLevel;  //评分等级

        @Override
        public String toString() {
                return "Score{" +
                        "scoreId=" + scoreId +
                        ", studentId='" + studentId + '\'' +
                        ", courseId='" + courseId + '\'' +
                        ", midtermGrade='" + midtermGrade + '\'' +
                        ", finalGrade='" + finalGrade + '\'' +
                        ", gradeLevel='" + gradeLevel + '\'' +
                        '}';
        }

        public Integer getScoreId() {
                return scoreId;
        }

        public void setScoreId(Integer scoreId) {
                this.scoreId = scoreId;
        }

        public String getStudentId() {
                return studentId;
        }

        public void setStudentId(String studentId) {
                this.studentId = studentId;
        }

        public String getCourseId() {
                return courseId;
        }

        public void setCourseId(String courseId) {
                this.courseId = courseId;
        }

        public String getMidtermGrade() {
                return midtermGrade;
        }

        public void setMidtermGrade(String midtermGrade) {
                this.midtermGrade = midtermGrade;
        }

        public String getFinalGrade() {
                return finalGrade;
        }

        public void setFinalGrade(String finalGrade) {
                this.finalGrade = finalGrade;
        }

        public String getGradeLevel() {
                return gradeLevel;
        }

        public void setGradeLevel(String gradeLevel) {
                this.gradeLevel = gradeLevel;
        }
}
