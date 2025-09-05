public class Sector {
    private int sectorId;
    private String sectorName;
//empty like default consrtc.
    public Sector() {}
    //constr. with two params
    public Sector(String sectorName, int sectorId) {
        this.sectorName = sectorName;
        this.sectorId = sectorId;
    }

    public int getSectorId() {
        return sectorId;
    }

    public void setSectorId(int sectorId) {
        this.sectorId = sectorId;
    }

    public String getSectorName() {
        return sectorName;
    }

    public void setSectorName(String sectorName) {
        this.sectorName = sectorName;
    }
//toString to print the objects...
    @Override
    public String toString() {
        return "Sector{" +
                "sectorId=" + sectorId +
                ", sectorName='" + sectorName + '\'' +
                '}';
    }
}

