package project;
// 매치 데이터 - 매치명, 장소, 최대인원, 현재인원
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Match implements Serializable {
	
    private String matchId;
    private String area;
    private String gender; // 남/여 구분
    private int level;     // 1:입문, 2:중급, 3:상급
    private LocalDateTime dateTime;
    private int maxPlayers;
    private List<User> participants = new ArrayList<>();
    private String status = "모집중"; // 모집중/마감

    public Match(String matchId, String area, String gender, int level, LocalDateTime dateTime, int maxPlayers){
        this.matchId = matchId;
        this.area = area;
        this.gender = gender;
        this.level = level;
        this.dateTime = dateTime;
        this.maxPlayers = maxPlayers;
    }

    public String getMatchId() { return matchId; }
    public String getArea() { return area; }
    public String getGender() { return gender; }
    public int getLevel() { return level; }
    public String getStatus() { return status; }
    public int getMaxPlayers() { return maxPlayers; }
    public List<User> getParticipants() { return participants; }

    public boolean join(User user) {
        if(participants.contains(user)) return false;
        if(participants.size() >= maxPlayers){ status = "마감"; return false; }
        participants.add(user);
        if(participants.size() >= maxPlayers) status = "마감";
        return true;
    }
    
    public void addParticipant(User user) {
        if (!participants.contains(user) && participants.size() < maxPlayers) {
            participants.add(user);
            if (participants.size() >= maxPlayers) {
                status = "마감";
            }
        }
    }

    @Override
    public String toString() {
        String lvl = switch (level) { case 1 -> "입문"; case 2 -> "중급"; case 3 -> "상급"; default -> "미정"; };
        return String.format("[%s] %s | 성별 : %s | 레벨 : %s | 상태 : %s (%d/%d명)",
                matchId, area, gender, lvl, status, participants.size(), maxPlayers);
    }
}