package app;
import java.util.Scanner;

public class MainApp {
	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("=== 成績判定ツール ===");
			System.out.print("名前を入力してください: ");
			String name = sc.nextLine();
			if (name.equals("")) {
				throw new Exception();
			}
			System.out.print("点数を入力してください (0-100): ");
			int score = sc.nextInt();

			String grade;
			if (score >= 90) {
				grade = "S";
			} else if (score >= 80) {
				grade = "A";
			} else if (score >= 70) {
				grade = "B";
			} else if (score >= 60)
				grade = "C";
			else
				grade = "F（不合格）";

			System.out.println("-------------------");
			System.out.println(name + " さんの評価: " + grade);
			sc.close();
		} catch (Exception e) {
			System.out.print("入力項目に不備があります ");
		}

	}
}