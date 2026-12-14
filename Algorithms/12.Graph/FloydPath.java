import java.util.*;

public class FloydPath {
    static final int INF = 1_000_000_000;

    public static void floydWithPath(int[][] C) {
        int n = C.length;
        int[][] A = new int[n][n];
        int[][] next = new int[n][n];

        // 1. Khởi tạo ma trận A và ma trận vết next
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = C[i][j];
                if (C[i][j] < INF && i != j) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        // 2. Cập nhật khoảng cách và vết đường đi
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (A[i][k] == INF) continue;
                for (int j = 0; j < n; j++) {
                    if (A[k][j] == INF) continue;
                    if (A[i][k] + A[k][j] < A[i][j]) {
                        A[i][j] = A[i][k] + A[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        // Ví dụ: In đường đi từ đỉnh 1 đến đỉnh 3 (chỉ số mảng 0 -> 2)
        printPath(0, 2, A, next);
    }

    public static void printPath(int u, int v, int[][] A, int[][] next) {
        if (next[u][v] == -1) {
            System.out.println("Khong co duong di tu " + (u + 1) + " den " + (v + 1));
            return;
        }

        List<Integer> path = new ArrayList<>();
        int curr = u;
        path.add(curr + 1);

        while (curr != v) {
            curr = next[curr][v];
            path.add(curr + 1);
        }

        System.out.println("Do dai ngan nhat: " + A[u][v]);
        System.out.println("Duong di: " + path);
    }

    public static void main(String[] args) {
        // Đồ thị ví dụ ở trang 43 trong slide (4 đỉnh)
        int[][] C = {
            {0,   5,   INF, INF},
            {50,  0,   15,  5  },
            {30,  INF, 0,   15 },
            {15,  INF, 5,   0  }
        };

        floydWithPath(C);
    }
}
