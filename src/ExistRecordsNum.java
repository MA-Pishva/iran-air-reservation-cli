import java.util.ArrayList;

public class ExistRecordsNum {
    private boolean exist;
    private ArrayList<Integer> recordsNum;

    public ExistRecordsNum() {
        exist = false;
    }

    public boolean getExist() {
        return exist;
    }

    public void setExist(boolean exist) {
        this.exist = exist;
    }

    public ArrayList<Integer> getRecordsNum() {
        return recordsNum;
    }

    public void setRecordsNum(ArrayList<Integer> recordsNum) {
        this.recordsNum = recordsNum;
    }
}
