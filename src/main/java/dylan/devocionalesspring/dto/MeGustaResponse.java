package dylan.devocionalesspring.dto;

public class MeGustaResponse {
    private boolean meGusta;
    private long totalMeGustas;

    public MeGustaResponse(boolean meGusta, long totalMeGustas) {
        this.meGusta = meGusta;
        this.totalMeGustas = totalMeGustas;
    }

    public boolean isMeGusta() {
        return meGusta;
    }

    public long getTotalMeGustas() {
        return totalMeGustas;
    }
}
