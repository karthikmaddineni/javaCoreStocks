package eurekaAccounts.stocks.vo;

public class SubSectorVO {
    private int subSectorId;
    private int sectorId;
    private String subSectorName;

    public SubSectorVO() {
    }

    @Override
    public String toString() {
        return "SubSectorVO{" +
                "subSectorId=" + subSectorId +
                ", sectorId=" + sectorId +
                ", subSectorName='" + subSectorName + '\'' +
                '}';
    }

    public int getSectorId() {
        return sectorId;
    }

    public void setSectorId(int sectorId) {
        this.sectorId = sectorId;
    }

    public int getSubSectorId() {
        return subSectorId;
    }

    public void setSubSectorId(int subSectorId) {
        this.subSectorId = subSectorId;
    }

    public String getSubSectorName() {
        return subSectorName;
    }

    public void setSubSectorName(String subSectorName) {
        this.subSectorName = subSectorName;
    }
}
