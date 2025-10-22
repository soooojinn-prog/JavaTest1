package project;
// 회원 데이터 - 아이디, 비밀번호, 신청한 매치 목록
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class User implements Serializable {

	private String id;
	private String password;
	private String name;
	private String gender;
	private String area;
	private int level; // 1:입문, 2:중급, 3:상급
	private int matchCount = 0;
	private int points = 0;
	
	private List<String> appliedMatches = new ArrayList<>();

	public List<String> getAppliedMatches() {return appliedMatches;}

	public void setAppliedMatches(List<String> appliedMatches) {
		this.appliedMatches = appliedMatches; }

	public User(String id, String pw, String name, String gender, String area, int level) {
		this.id = id;
		this.password = pw;
		this.name = name;
		this.gender = gender;
		this.area = area;
		this.level = level;
	}

	// Getter/Setter
	public String getId() {return id;}
	public String getPassword() {return password;}
	public String getName() {return name;}
	public String getGender() {return gender;}
	public String getArea() {return area;}
	public int getLevel() {return level;}
	public int getMatchCount() {return matchCount;}
	public int getPoints() {return points;}

	// 매치 참여 시 증가
	public void increaseMatchCount() {
		matchCount++;
		points += 10;
	}

	@Override
    public String toString() {
        String lvl = switch(level){
            case 1 -> "입문"; case 2 -> "중급"; case 3 -> "상급"; default -> "미정";
        };
        return String.format("%s (%s) | 지역:%s | 레벨:%s | 매치:%d회 | 포인트:%d",
                name, gender, area, lvl, matchCount, points);
    }
	
}