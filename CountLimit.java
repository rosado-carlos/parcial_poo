package MID_TERM;

public final class CountLimit {
    private CountLimit() {}
    public static int countPieces(Piece[] pieces){
        if  (pieces == null || pieces.length == 0) return 0;
        return pieces.length;
    }

}
