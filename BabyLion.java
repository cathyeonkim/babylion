import java.util.Scanner;

public class BabyLion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("저장할 아기사자 수를 입력해주세요. : ");
        int babylionNum = Integer.parseInt(sc.nextLine());

        if (babylionNum >= 5) {
            String[] babylionNames = new String[babylionNum];
            System.out.println("아기사자 이름을 입력해주세요. : ");

            for (int i = 0; i < babylionNum; i++) {
                babylionNames[i] = sc.nextLine();
            }
            System.out.println("아기사자 명단을 최종적으로 출력합니다. : " );
            for (int i = 0; i < babylionNum; i++) {
                System.out.println(babylionNames[i]);
            }
        }
        else {
            System.out.println("저장할 아기사자 수를 5 이상 입력해주세요. : ");
        }
    }
}