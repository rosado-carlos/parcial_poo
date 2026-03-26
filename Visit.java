package MID_TERM;

import java.util.Arrays;

public class Visit {
    private int idVisit;
    private String name_guia;
    private Piece[] pieces;
    private int maxCountPieces = 5;
    private int validation_id = 0;
    private int id_count = 0;

    public Visit(int idVisit, String name_guia, Piece[] pieces){
        this.idVisit = idVisit;
        this.name_guia = name_guia;
        this.pieces = pieces;
    }

    public Piece[] validationPieces(Piece[] pieces)
    throws DuplicatePiecesInVisitException,
            MaxCountPiecesExcededException{
        for(int i = 0; i < pieces.length; i++) {
            validation_id = pieces[i].getId();
            for(Piece piece : pieces){
                if (validation_id == piece.getId()) {
                    id_count++;
                }
                if (id_count >= 2){
                    validation_id = 0;
                    id_count = 0;
                    throw new DuplicatePiecesInVisitException("The Piece " + pieces[i].toString() + "is duplicated");
                }
            }
        }
        if (CountLimit.countPieces(pieces)>maxCountPieces){
            validation_id = 0;
            id_count = 0;
            throw new MaxCountPiecesExcededException("The number of pieces in this visit is bigger than 5. Number of Pieces: "
                    + CountLimit.countPieces(pieces));
        };
        validation_id = 0;
        id_count = 0;
        return pieces;
    }
    @Override
    public String toString() {
        return "The Visit identified by " + this.idVisit + " has the next characteristics:" +
                "\nGuia: " + this.name_guia +
                "\nPieces: " + Arrays.toString(this.pieces);
    }

}
