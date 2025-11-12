import java.util.Scanner;

class TTT {
	public static Scanner scan = new Scanner(System.in);
	public static char[][] board = { { '-', '-', '-' }, { '-', '-', '-' }, { '-', '-', '-' } };
	public static char current_symbol = 'x';

	public static void display() {
		for (char[] string : board) {
			System.out.println(string);
		}
	}

	public static boolean check_user_value(byte user_val) {
		if (0 <= user_val && user_val < 3) {
			return true;
		} else {
			return false;
		}
	}

	public static void swap_symbol(char symbol) {
		if (symbol == 'x') {
			current_symbol = 'o';
		} else {
			current_symbol = 'x';
		}
	}

	public static boolean check_win() {
		for (int i = 0; i < board.length; i++) {
			if (board[i][0] == board[i][1] && board[i][2] == board[i][1] && board[i][0] == 'o') {
				System.out.println("o wins");
				return false;
			} else if (board[i][0] == board[i][1] && board[i][2] == board[i][1] && board[i][0] == 'x') {
				System.out.println("x wins");
				return false;
			} else if (board[0][i] == board[1][i] && board[2][i] == board[1][i] && board[0][i] == 'o') {
				System.out.println("o wins");
				return false;
			} else if (board[0][i] == board[1][i] && board[2][i] == board[1][i] && board[0][i] == 'x') {
				System.out.println("x wins");
				return false;
			}
		}
		if (board[0][0] == board[1][1] && board[2][2] == board[1][1] && board[0][0] == 'x') {
			System.out.println("x wins");
			return false;
		} else if (board[0][0] == board[1][1] && board[2][2] == board[1][1] && board[0][0] == 'o') {
			System.out.println("o wins");
			return false;
		} else if (board[0][2] == board[1][1] && board[2][0] == board[1][1] && board[0][2] == 'x') {
			System.out.println("x wins");
			return false;
		} else if (board[0][2] == board[1][1] && board[2][0] == board[1][1] && board[0][2] == 'o') {
			System.out.println("o wins");
			return false;
		} else if (!(board[0][0] == '-' || board[0][1] == '-' || board[0][2] == '-' || board[1][0] == '-'
				|| board[1][1] == '-' || board[1][2] == '-' || board[2][0] == '-' || board[2][1] == '-'
				|| board[2][2] == '-')) {
			System.out.println("draw");
			return false;
		}
		return true;
	}

	public static void change_grid() {
		while (true) {
			try {
				System.out.println("choose the column you play in(0/1/2)");
				byte col = scan.nextByte();
				System.out.println("choose the line you play in(0/1/2)");
				byte line = scan.nextByte();
				if (check_user_value(col) && check_user_value(line)) {
					if (board[line][col] == '-') {
						board[line][col] = current_symbol;
						swap_symbol(current_symbol);
						break;
					} else {
						System.out.println("space is already taken");
					}
				} else {
					System.out.println("only a number between 0 and 2 is allowed");
				}
			} catch (Exception e) {
				System.out.println("only a number between 0 and 2 is allowed");
				scan.nextLine();
			}
		}
	}

	public static void main(String[] none) {
		display();
		while (check_win()) {
			change_grid();
			display();
		}
		scan.close();
	}
}
