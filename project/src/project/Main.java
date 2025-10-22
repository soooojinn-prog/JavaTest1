package project;
// 콘솔 메뉴 관리 - 메뉴 출력, 입출력 처리
import java.util.Scanner;

//	⚽ 소셜 풋살 매치 프로그램 ⚽
public class Main {
	public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	UserManager userManager = new UserManager();
	MatchManager matchManager = new MatchManager();
	AdminManager adminManager = new AdminManager(matchManager);
	User loginUser = null;

	while (true) {
		try { 
			System.out.println("====================================");
			System.out.println("       ⚽ 풋살 소셜 매치 프로그램 ⚽       ");
			System.out.println("====================================");
			
			// 로그인 여부에 따라 메뉴 다르게 출력
			if (loginUser == null) {
				System.out.println("1. 회원가입");
				System.out.println("2. 로그인");
			}
			System.out.println("3. 매치 목록 보기");
			System.out.println("4. 매치 신청");
			System.out.println("5. 내 정보(매치) 보기");
			System.out.println("6. 관리자 설정");
			
			if (loginUser != null) {
				System.out.println("7. 로그아웃");
			}
			System.out.println("0. 종료");
			System.out.print("선택 >> ");
	
			int menu = sc.nextInt();
	
			switch (menu) {
				case 1 :
					if (loginUser == null)
						userManager.register(sc);
					else
						System.out.println("⚠️ 이미 로그인 중입니다.");
				case 2 :
					if (loginUser == null) {
						loginUser = userManager.login(sc);
					} else {
						System.out.println("⚠️ 이미 로그인 중입니다.");
					} break;
				case 3 : matchManager.showAllMatches(); break;
				case 4 : matchManager.joinMatch(sc, userManager.getCurrentUser()); break;
				case 5 : userManager.showMyInfo(); matchManager.showMyMatches(userManager.getCurrentUser()); break;
				case 6 : adminManager.showAdminMenu(sc); break;
				case 7 :
					if (loginUser != null) {
						loginUser = null;
						System.out.println("✅ 로그아웃되었습니다.");
					} else {
						System.out.println("⚠️ 로그인 상태가 아닙니다.");
					} break;
				case 0 : 
					System.out.println("[저장 중...]");
					System.out.println("✅ 프로그램을 종료합니다.");
					FileUtil.saveData(userManager.getUsers(), "users.dat");
	                FileUtil.saveData(matchManager.getMatches(), "matches.dat");
					sc.close();
					return;
				default :
					System.out.println("⚠️ 잘못된 입력입니다.\n");
					break;
				} // switch
			
		} // try
		catch (Exception e) {
			System.out.println("입력이 잘못되었습니다. 다시 입력해주세요.");
			if (sc.hasNextLine()) { sc.nextLine(); }
			continue;
		}
	} // while
	
	} // main
		
}

	
	
