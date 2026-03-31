import java.util.Scanner;

public class play {
    static Scanner sc = new Scanner(System.in);
    static schedule s = new schedule();
    static String username;

    public static void main(String[] args) {
        System.out.print("사용자 이름을 입력해주세요. >> ");
        username = sc.nextLine();

        while (true) {
            printMenu();
            int answer = sc.nextInt();
            sc.nextLine();

            if (answer == 1) {
                addSchedule();
            }
            else if (answer == 2) {
                checkSchedule();
            }
            else if (answer == 0) {
                System.out.println("프로그램을 종료합니다.");
                break;
            }
            else {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }

    public static void printMenu() {
        System.out.println();
        System.out.println(username + "님의 Todo-List");
        System.out.println("=====================================================");
        System.out.println("Add Schedule >> 1");
        System.out.println("Check My Schedule >> 2");
        System.out.println("Exit >> 0");
        System.out.print("입력 >> ");
    }

    public static void addSchedule() {
        while (true) {
            System.out.print("추가할 일정의 제목 >> ");
            String plan = sc.nextLine();
            s.storeSchedule(plan);

            System.out.print("일정의 중요도를 입력해주세요 (A: 급함, B: 보통, C: 여유로움) >> ");
            char importance = sc.nextLine().charAt(0);

            int n = s.checkImportance(importance);
            if (n == 1) {
                continue;
            }

            System.out.print("더 추가하시겠습니까? (Y/N) >> ");
            char answer = sc.nextLine().charAt(0);

            if (answer == 'N' || answer == 'n') {
                break;
            }
        }
    }

    public static void checkSchedule() {
        s.printAllSchedule();

        if (s.getCount() == 0) {
            return;
        }

        System.out.print("완료 처리할 일정 번호를 입력하세요. (없으면 0) >> ");
        int num = sc.nextInt();
        sc.nextLine();

        if (num == 0) {
            return;
        }

        s.finishSchedule(num - 1);
    }
}