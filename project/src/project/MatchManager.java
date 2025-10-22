package project;
// 매치 목록, 매치 검색, 인원 제한 관리
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MatchManager {

	private List<Match> matches = new ArrayList<>();
	private static final String FILE_PATH = "matches.dat";
	
	public List<Match> getMatches() { return matches; } // MatchManager 내부의 매치 리스트 반환
	
	public MatchManager() {
		matches = FileUtil.loadData(FILE_PATH);
		// 처음 실행 시 기본 매치 등록
		if (matches.isEmpty()) {
			matches.add(new Match("M01", "서울 용산", "남", 2, java.time.LocalDateTime.of(2025, 10, 23, 20, 0), 10));
			matches.add(new Match("M02", "서울 강남", "여", 1, java.time.LocalDateTime.of(2025, 10, 24, 19, 0), 8));
			matches.add(new Match("M03", "부산 해운대", "남", 3, java.time.LocalDateTime.of(2025, 10, 25, 18, 0), 10));
			matches.add(new Match("M04", "인천 송도", "남", 1, java.time.LocalDateTime.of(2025, 10, 26, 17, 0), 8));
			matches.add(new Match("M05", "대구 수성", "여", 2, java.time.LocalDateTime.of(2025, 10, 27, 20, 0), 10));
			matches.add(new Match("M06", "서울 강서", "남", 2, java.time.LocalDateTime.of(2025, 10, 28, 19, 0), 12));
			matches.add(new Match("M07", "서울 마포", "혼성", 2, java.time.LocalDateTime.of(2025, 10, 29, 20, 0), 15));
			// 파일로 저장
			FileUtil.saveData(matches, FILE_PATH); 
		}
	}

	public void showAllMatches() {
		System.out.println("\n=== 매치 목록 ===");
		for (Match m : matches)
			System.out.println(m);
	}

	public void joinMatch (Scanner sc, User user) throws Exception {
		if (user == null) {
			System.out.println("⚠️ 로그인 후 이용해주세요.\n");
			return;
		}

		showAllMatches();
		System.out.print("신청할 매치 ID 입력 : ");
		String id = sc.next();

		Match match = findMatchById(id);
		if (match == null) {
			System.out.println("❌ 해당 매치를 찾을 수 없습니다.\n");
			return;
		}

		// ✅ 성별 제한 (혼성 허용)
		String matchGender = match.getGender(); // "남", "여", "혼성"
		String userGender = user.getGender(); // "남" 또는 "여"

		if (!matchGender.equals("혼성") && !matchGender.equals(userGender)) {
			System.out.println("❌ 성별이 맞지 않아 신청할 수 없습니다. (혼성 매치는 남녀 모두 가능)");
			return;
		}

		// ✅ 인원 제한
		if (match.getParticipants().size() >= match.getMaxPlayers()) {
			System.out.println("⚠️ 정원이 초과되어 신청할 수 없습니다.");
			return;
		}

		// ✅ 중복 신청 방지
		if (user.getAppliedMatches().contains(match.getMatchId())) {
			System.out.println("⚠️ 이미 신청한 매치입니다.");
			return;
		}

		// ✅ 레벨 경고
		if (!checkLevelWarning(sc, match)) {
			System.out.println("신청이 취소되었습니다.\n");
			return;
		}

		// ✅ 신청 성공 처리
		match.addParticipant(user);
		user.getAppliedMatches().add(match.getMatchId());
		user.increaseMatchCount();
		FileUtil.saveData(matches, FILE_PATH);

		System.out.println("✅ 매치 신청 완료!\n");
	}

	// ✅ 레벨 확인 (입문 / 상급 안내)
	private boolean checkLevelWarning(Scanner sc, Match match) {
		if (match.getLevel() == 3) {
			System.out.print("⚠️ 높은 레벨의 매치입니다. 신청하시겠습니까? (Y/N): ");
			String input = sc.next();
			return input.equalsIgnoreCase("Y");
		} else if (match.getLevel() == 1) {
			System.out.print("⚠️ 초보 매치입니다. 신청하시겠습니까? (Y/N): ");
			String input = sc.next();
			return input.equalsIgnoreCase("Y");
		}
		return true; // 레벨 2는 바로 신청 가능
	}

	public void showMyMatches(User user) {
		if (user == null) {
			System.out.println("⚠️ 로그인 후 이용해주세요.\n");
			return;
		}
		System.out.println("\n=== 내가 신청한 매치 ===");
		boolean found = false;
		for (Match m : matches) {
			if (m.getParticipants().contains(user)) {
				System.out.println(m);
				found = true;
			}
		}
		if (!found)
			System.out.println("신청한 매치가 없습니다.\n");
	}
	
	// 매치 ID로 매치를 찾는 메서드
	private Match findMatchById(String id) {
	    for (Match m : matches) {
	        if (m.getMatchId().equals(id)) {
	            return m;
	        }
	    }
	    return null; // 없으면 null 반환
	}
	
	public void addMatch(Match match) {
		matches.add(match);
		FileUtil.saveData(matches, FILE_PATH);
		System.out.println("✅ 매치 등록 완료!\n");
	}

	public void removeMatch(String matchId) {
		matches.removeIf(m -> m.getMatchId().equals(matchId));
		FileUtil.saveData(matches, FILE_PATH);
		System.out.println("✅ 매치 삭제 완료!\n");
	}
	
}
