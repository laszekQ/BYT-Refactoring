package ex6;

public class TicTacToe {
	public StringBuffer board;

	public TicTacToe(String s) {
		board = new StringBuffer(s);
	}

	public TicTacToe(String s, int position, char player) {
		board = new StringBuffer(s);
		board.setCharAt(position, player);
	}

	public int suggestMove(char player) {
		for (int i = 0; i < 9; i++) {
			if (board.charAt(i) == '-') {
				TicTacToe game = makeMove(i, player);
				if (game.winner() == player)
					return i;
			}
		}

		for (int i = 0; i < 9; i++) {
			if (board.charAt(i) == '-')
				return i;
		}

		return -1;
	}

	public TicTacToe makeMove(int i, char player) {
		return new TicTacToe(board.toString(), i, player);
	}

	/*
	* here we Extract to Methods again for code readability and easier debugging
	* */
	public char winner() {
		char win = '-';
		win = checkHorizontal() > win ? checkHorizontal() : win;
		win = checkVertical() > win ? checkVertical() : win;
		win = checkDiagonal() > win ? checkDiagonal() : win;
		return win;
	}

	private char checkDiagonal()
	{
		if (checkLine(0, 4, 8))
			return board.charAt(0);
		if (checkLine(2, 4, 6))
			return board.charAt(2);
		return '-';
	}

	private char checkVertical()
	{
		for (int i = 0; i < 3; ++i)
			if (checkLine(i, i + 3, i + 6))
				return board.charAt(i);
		return '-';
	}

	private char checkHorizontal()
	{
		for (int i = 0; i < 9; i += 3)
			if (checkLine(i, i + 1, i + 2))
				return board.charAt(i);
		return '-';
	}

	private boolean checkLine(int x, int y, int z)
	{
		return board.charAt(x) != '-' && board.charAt(x) == board.charAt(y) && board.charAt(y) == board.charAt(z);
	}
}
