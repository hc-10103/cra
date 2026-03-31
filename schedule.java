public class schedule {
    private boolean[] isDone = new boolean[100];
    private String[][] plan = new String[100][2];
    private int count = 0;

    public void storeSchedule(String plan) {
        this.plan[count][1] = plan;
    }

    public boolean checkIsDone(int n) {
        return isDone[n];
    }

    public int checkImportance(char importance) {
        if (importance == 'A')  {
            this.plan[count][0] = "A";
            count++;
            return 0;
        }
        else if (importance == 'B') {
            this.plan[count][0] = "B";
            count++;
            return 0;
        }
        else if (importance == 'C') {
            this.plan[count][0] = "C";
            count++;
            return 0;
        }
        else {
            System.out.println("잘못된 입력입니다.");
            return 1;
        }
    }

    public void sortPlan() {
        String[][] sortedPlan = new String[100][2];
        boolean[] sortedDone = new boolean[100];
        int j = 0;
        int i;

        for (i = 0; i < count; i++) {
            if (this.plan[i][0].equals("A")) {
                sortedPlan[j][0] = plan[i][0];
                sortedPlan[j][1] = plan[i][1];
                sortedDone[j] = isDone[i];
                j++;
            }
        }
        for (i = 0; i < count; i++) {
            if (this.plan[i][0].equals("B")) {
                sortedPlan[j][0] = plan[i][0];
                sortedPlan[j][1] = plan[i][1];
                sortedDone[j] = isDone[i];
                j++;
            }
        }
        for (i = 0; i < count; i++) {
            if (this.plan[i][0].equals("C")) {
                sortedPlan[j][0] = plan[i][0];
                sortedPlan[j][1] = plan[i][1];
                sortedDone[j] = isDone[i];
                j++;
            }
        }

        for (i = 0; i < count; i++) {
            plan[i][0] = sortedPlan[i][0];
            plan[i][1] = sortedPlan[i][1];
            isDone[i] = sortedDone[i];
        }
    }

    public void printAllSchedule() {
        sortPlan();

        if (count == 0) {
            System.out.println("등록된 일정이 없습니다.");
            return;
        }

        System.out.println("===== 일정 목록 =====");
        for (int i = 0; i < count; i++) {
            System.out.print((i + 1) + ". ");
            System.out.print("[" + plan[i][0] + "] ");
            System.out.print(plan[i][1] + " ");

            if (isDone[i]) {
                System.out.println("(완료)");
            } else {
                System.out.println("(미완료)");
            }
        }
    }

    public void finishSchedule(int n) {
        if (n >= 0 && n < count) {
            isDone[n] = true;
            System.out.println("해당 일정을 완료 처리했습니다.");
        } else {
            System.out.println("잘못된 번호입니다.");
        }
    }

    public int getCount() {
        return count;
    }
}