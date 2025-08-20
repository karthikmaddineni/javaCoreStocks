public class SubSectorLookup {
    private String SubSectorName;
    private int SectorId;

    public SubSectorLookup() {

    }

    public SubSectorLookup(String subSectorName, int sectorId) {
        this.SubSectorName = subSectorName;
        this.SectorId = sectorId;
    }

    public String getSubSectorName() {
        return SubSectorName;
    }

    public void setSubSectorName(String subSectorName) {
        SubSectorName = subSectorName;
    }

    public int getSectorId() {
        return SectorId;
    }

    public void setSectorId(int sectorId) {
        SectorId = sectorId;
    }

    @Override
    public String toString() {
        return "SubSectorLookup{" +
                "SubSectorName='" + SubSectorName + '\'' +
                ", SectorId=" + SectorId +
                '}';
    }
}
