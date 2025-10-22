package project;
// 파일 저장, 불러오기
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {
	
	/**
	 * 파일에서 데이터 불러오기
	 * 
	 * @param path 파일 경로
	 * @param <T>  객체 타입
	 * @return 저장된 리스트, 파일 없으면 빈 리스트 반환
	 */
	@SuppressWarnings("unchecked")
	public static <T> List<T> loadData(String path) {
		File file = new File(path);
		if (!file.exists())
			return new ArrayList<>(); // 파일 없으면 빈 리스트

		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
			return (List<T>) ois.readObject();
		} catch (Exception e) {
			System.out.println("⚠️ 데이터 불러오기 실패: " + e.getMessage());
			return new ArrayList<>();
		}
	}

	/**
	 * 리스트 데이터를 파일로 저장
	 * 
	 * @param list 저장할 리스트
	 * @param path 파일 경로
	 * @param <T>  객체 타입
	 */
	public static <T> void saveData(List<T> list, String path) {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
			oos.writeObject(list);
		} catch (IOException e) {
			System.out.println("⚠️ 데이터 저장 실패: " + e.getMessage());
		}
	}
    
}
