package Repository;

/**
 * Container for the current match configuration.
 */
public class MatchData {
    private String kingdomName;
    private String mapName;
    private boolean noAlliances;
    private boolean extraIncomes;
    private boolean regicide;
    private boolean cheats;

    public String getKingdomName() {
        return kingdomName;
    }

    public void setKingdomName(String kingdomName) {
        this.kingdomName = kingdomName;
    }

    public String getMapName() {
        return mapName;
    }

    public void setMapName(String mapName) {
        this.mapName = mapName;
    }

    public boolean isNoAlliances() {
        return noAlliances;
    }

    public void setNoAlliances(boolean noAlliances) {
        this.noAlliances = noAlliances;
    }

    public boolean isNoExtraIncomes() {
        return extraIncomes;
    }

    public void setNoExtraIncomes(boolean noExtraIncomes) {
        this.extraIncomes = noExtraIncomes;
    }

    public boolean isIrregularity() {
        return regicide;
    }

    public void setIrregularity(boolean regicide) {
        this.regicide = regicide;
    }

    public boolean isTruces() {
        return cheats;
    }

    public void setTruces(boolean cheats) {
        this.cheats = cheats;
    }

}

