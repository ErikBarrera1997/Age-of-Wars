package Repository;

/**
 * Stores temporary selections from the match configuration screens.
 */
public final class MatchSelectionState {
    private static String selectedKingdom;
    private static String selectedMap;
    private static boolean noAlliances;
    private static boolean noExtraIncomes;
    private static boolean irregularity;
    private static boolean cheats;

    private MatchSelectionState() {
    }

    public static String getSelectedKingdom() {
        return selectedKingdom;
    }

    public static void setSelectedKingdom(String selectedKingdom) {
        MatchSelectionState.selectedKingdom = selectedKingdom;
    }

    public static String getSelectedMap() {
        return selectedMap;
    }

    public static void setSelectedMap(String selectedMap) {
        MatchSelectionState.selectedMap = selectedMap;
    }

    public static boolean isNoAlliances() {
        return noAlliances;
    }

    public static void setNoAlliances(boolean noAlliances) {
        MatchSelectionState.noAlliances = noAlliances;
    }

    public static boolean isNoExtraIncomes() {
        return noExtraIncomes;
    }

    public static void setNoExtraIncomes(boolean noExtraIncomes) {
        MatchSelectionState.noExtraIncomes = noExtraIncomes;
    }

    public static boolean isIrregularity() {
        return irregularity;
    }

    public static void setIrregularity(boolean irregularity) {
        MatchSelectionState.irregularity = irregularity;
    }

    public static boolean isTruces() {
        return cheats;
    }

    public static void setTruces(boolean truces) {
        MatchSelectionState.cheats = truces;
    }
}
