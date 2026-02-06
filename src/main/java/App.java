import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.IntStream;

public class App {
    int lastId = 0;
    Scanner sc = new Scanner(System.in);
    ArrayList<WiseSaying> ws = new ArrayList<>();

    public void run() {

        System.out.println("== 명언 앱 ==");

        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();

            if (cmd.equals("종료")) {
                break;
            } else if (cmd.equals("등록")) {
                actionWrite();
            } else if (cmd.equals("목록")) {
                actionList();
            } else if (cmd.startsWith("삭제")) {
                actionDelete(cmd);
            } else if (cmd.startsWith("수정")) {
                actionModify(cmd);
            }
        }
    }

    private void actionModify(String cmd) {
        int id = Integer.parseInt(cmd.split("=")[1]);

        int modifyTargetIdx = findIndexById(id);
        if (modifyTargetIdx != -1){
            System.out.println("명언(기존) : %s".formatted(ws.get(modifyTargetIdx).getContent()));
            System.out.print("명언: ");
            String content = sc.nextLine();
            System.out.println("작가(기존) : %s".formatted(ws.get(modifyTargetIdx).getAuthor()));
            System.out.print("작가: ");
            String author = sc.nextLine();
            modify(modifyTargetIdx, content, author);
        }
        else System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
    }
    private void modify(int idx, String content, String author) {
        ws.get(idx).setContent(content);
        ws.get(idx).setAuthor(author);
    }

    private void actionDelete(String cmd) {
        int id = Integer.parseInt(cmd.split("=")[1]);
        boolean check = delete(id);
        if (check == true) System.out.println("%d번 명언이 삭제되었습니다.".formatted(id));
        else System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
    }

    private boolean delete(int deleteTarget) {
        return ws.removeIf((target) -> target.getId() == deleteTarget);
    }

    private void actionList() {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("----------------------");

        for (WiseSaying wiseSaying : ws.reversed()) {
            System.out.printf("%d / %s / %s\n", wiseSaying.getId(), wiseSaying.getAuthor(), wiseSaying.getContent());
        }
    }

    private void actionWrite() {
        System.out.print("명언: ");
        String content = sc.nextLine();
        System.out.print("작가: ");
        String author = sc.nextLine();
        write(content, author);
        System.out.println(lastId + "번 명언이 등록되었습니다.");
    }

    private void write(String content, String author) {
        WiseSaying wiseSaying = new WiseSaying(++lastId, content, author);
        ws.add(wiseSaying);
    }

    private int findIndexById(int id) {
        return IntStream
                .range(0, ws.size())
                .filter((i) -> ws.get(i).getId() == id)
                .findFirst()
                .orElse(-1);
    }
}


