package core

import com.github.bhlangonijr.chesslib.Board
import com.github.bhlangonijr.chesslib.Square

object ChessEngineWrapper {

    /**
     * Validates if the user's drag-and-drop coordinates match the expected SAN move.
     * * @param start The square the piece was dragged from (e.g., "e2")
     * @param end The square the piece was dropped on (e.g., "e4")
     * @param expectedSan The correct string from your database queue (e.g., "e4", "Nf3")
     * @param currentFen The current state of the board before the move
     */
    fun isMoveCorrect(start: String, end: String, expectedSan: String, currentFen: String): Boolean {
        val board = Board()
        board.loadFromFen(currentFen)

        // 1. Parse the user's UI coordinates into chesslib Square enums
        val userFrom = Square.valueOf(start.uppercase())
        val userTo = Square.valueOf(end.uppercase())

        // 2. Ask the engine to execute the expected SAN move from the database
        val isLegalExpectedMove = board.doMove(expectedSan)

        if (!isLegalExpectedMove) return false

        // 3. Extract the raw start/end coordinates that the SAN string actually resolved to
        val engineMove = board.backup.last.move

        // 4. If the expected SAN move lands on the same squares the user dragged, it is correct!
        // Note: If you add pawn promotions later, you will also compare userPromotion == engineMove.promotion.
        return engineMove.from == userFrom && engineMove.to == userTo
    }

    /**
     * Utility function: Call this after a successful move (either by the user or the computer)
     * to get the new FEN string so you can update your Compose UI State.
     */
    fun getFenAfterMove(sanMove: String, currentFen: String): String {
        val board = Board()
        board.loadFromFen(currentFen)
        board.doMove(sanMove)
        return board.fen
    }
}