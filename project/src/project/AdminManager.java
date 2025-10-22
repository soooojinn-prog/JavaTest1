package project;
// 관리자 로그인, 매치 등록 및 삭제
import java.time.LocalDateTime;
import java.util.Scanner;

public class AdminManager {

	private MatchManager matchManager;
	private boolean isLoggedIn = false; // 관리자 로그인 상태 (처음엔 로그인 X -> false)
	
	public AdminManager(MatchManager matchManager) {
		this.matchManager = matchManager;
	}
	
	// 관리자 메뉴
	public void showAdminMenu(Scanner sc) throws Exception {
		while (true) {
			System.out.println("\n=== 관리자 메뉴 ===");
			System.out.println("1. 관리자 로그인");
			System.out.println("2. 매치 등록");
			System.out.println("3. 매치 삭제");
			System.out.println("4. 돌아가기");
			System.out.print("선택 >> ");
			
			int menu;
			try {
				menu = Integer.parseInt(sc.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("⚠️ 숫자를 입력해주세요.");
				continue;
			}
			
			switch (menu) {
				case 1 -> adminLogin(sc); 
				case 2 -> {
					if (!isLoggedIn) {
						System.out.println("⚠️ 관리자 로그인을 해주세요.");
						break;
					}
					registerMatch(sc);
				}
				case 3 -> {
					if (!isLoggedIn) {
						System.out.println("⚠️ 관리자 로그인을 해주세요.");
						break;
					}
					deleteMatch(sc);
				}
				case 4 -> {
					System.out.println("🔙 관리자 메뉴를 종료합니다.");
					return;
				}
				default -> System.out.println("⚠️ 잘못된 번호입니다.");
			}
		}
	}

	// 관리자 로그인
	private void adminLogin(Scanner sc) throws Exception {
		System.out.println("관리자 아이디 : ");
		String id = sc.nextLine();
		System.out.println("관리자 비밀번호 : ");
		String pw = sc.nextLine();
		
		if ( id.equals("admin") && pw.equals("1234") ) {
			isLoggedIn = true;
			System.out.println("✅ 관리자 로그인 성공!");
		} else {
			System.out.println("❌ 아이디 또는 비밀번호가 올바르지 않습니다.");
		}
	}
	
	// 매치 등록
	private void registerMatch(Scanner sc) throws Exception {
        try {
            System.out.print("매치 ID : ");
            String id = sc.nextLine();
            System.out.print("지역 : ");
            String area = sc.nextLine();
            System.out.print("성별 (남/여) : ");
            String gender = sc.nextLine();
            System.out.print("레벨 (1:입문/2:중급/3:상급) : ");
            int level = Integer.parseInt(sc.nextLine());
            System.out.print("날짜 (yyyy-MM-ddTHH:mm) : ");
            String dt = sc.nextLine();
            LocalDateTime dateTime = LocalDateTime.parse(dt);
            System.out.print("최대 인원 : ");
            int max = Integer.parseInt(sc.nextLine());

            Match match = new Match(id, area, gender, level, dateTime, max);
            matchManager.addMatch(match);
            System.out.println("✅ 매치 등록 완료!");
        } catch (Exception e) {
            System.out.println("⚠️ 입력 오류: " + e.getMessage());
        }
    }
	
	// 매치 삭제
	private void deleteMatch(Scanner sc) throws Exception {
		System.out.println("삭제할 매치 ID : ");
		String id = sc.nextLine();
		matchManager.removeMatch(id);
	}
	
	
	
}	
	