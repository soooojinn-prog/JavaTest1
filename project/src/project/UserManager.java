package project;
// 회원 가입, 로그인, 신청 중복 방지
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserManager {
	
	private List<User> users = new ArrayList<>();
	private User currentUser;
	private static final String FILE_PATH = "users.dat";

	public UserManager() { users = FileUtil.loadData(FILE_PATH); }

	public User getCurrentUser() { return currentUser; }
	
	public List<User> getUsers() { return users; } // UserManager 내부의 사용자 리스트 반환

	public void register(Scanner sc) throws Exception {
		System.out.println("[회원가입]");
		System.out.print("아이디 : ");
		String id = sc.next();
		System.out.print("비밀번호 : ");
		String pw = sc.next();
		System.out.print("이름 : ");
		String name = sc.next();
		System.out.print("성별(남/여) : ");
		String gender = sc.next();
		System.out.print("지역 : ");
		String area = sc.next();
		System.out.print("레벨 (1:입문/2:중급/3:상급) : ");
		int level = sc.nextInt();
		users.add(new User(id, pw, name, gender, area, level));
		FileUtil.saveData(users, FILE_PATH);
		System.out.println("✅ 회원가입 완료!\n");
	}

	public User login(Scanner sc) throws Exception {
		System.out.println("[로그인]");
		System.out.print("아이디 : ");
		String id = sc.next();
		System.out.print("비밀번호 : ");
		String pw = sc.next();
		
		for (User u : users) {
			if (u.getId().equals(id) && u.getPassword().equals(pw)) {
				System.out.printf("✅ 로그인 성공!");
				currentUser = u;
				return u;
			}
		}
		System.out.println("❌ 로그인 실패! 아이디 또는 비밀번호를 확인해주세요.");
		return null;
	}

	public void showMyInfo() {
		if (currentUser == null) {
			System.out.println("⚠️ 로그인 후 이용해주세요.\n");
			return;
		}
		System.out.println("\n=== 내 정보 ===");
		System.out.println(currentUser);
	}
	
}
