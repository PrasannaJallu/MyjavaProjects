package com.Projects;

import java.util.Scanner;

public class TicTocToy {
	static char[][] c = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static char player = 'x';

	static void displayBoard() {
		System.out.println("-------");
		for (char[] a : c) {
			System.out.print("|");

			for (char c1 : a) {
				System.out.print(c1 + "|");
			}
			System.out.println();
			System.out.println("-------");
		}
	}

	public static void main(String[] args) {
		boolean flag = true;
		Scanner sc = new Scanner(System.in);
		while (flag) {
			displayBoard();
			System.out.println("Enter row:");
			int row = sc.nextInt();
			System.out.println("Enter column:");
			int col = sc.nextInt();
			if (row < 0 || row > 2 || col < 0 || col > 2 || c[row][col] != ' ') {
			    System.out.println("Invalid move!!");
			    System.out.println("Select Again!!!");
			    continue;
			}

			c[row][col]=player;
			if(isWin()) {
				System.out.println("=========================================");
				displayBoard();
				System.out.println(player+"you won the game!!");
				break;
			}
			if(isDraw()) {
				displayBoard();
				System.out.println("Draw Match!!");
				break;
			}
			if (player == 'x') {
			    player = 'o';
			} else {
			    player = 'x';
			}
			}
	}

	static boolean isWin() {
		for (int i = 0; i <= 2; i++) {
			if (c[0][i] == player && c[1][i] == player && c[2][i] == player) {
				return true;
			}
		}
		for (int i = 0; i <= 2; i++) {
			if (c[i][0] == player && c[i][1] == player && c[i][2] == player) {
				return true;
			}
		}
		if (c[0][0] == player && c[1][1] == player && c[2][2] == player) {
			return true;
		}
		if (c[0][2] == player && c[1][1] == player && c[2][0] == player) {
			return true;
		}
		return false;
	}

	static boolean isDraw() {
		for (char[] a : c) {
			for (char a1 : a) {
				if (a1 == ' ') {
					return false;

				}
			}
		}
		return true;
	}

}
