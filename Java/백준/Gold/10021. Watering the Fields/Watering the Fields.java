import java.io.*;
import java.util.StringTokenizer;
import java.util.*;
public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int C = Integer.parseInt(st.nextToken());

        int[] x = new int[N];
        int[] y = new int[N];

        for(int i=0;i<N;i++){
            st = new StringTokenizer(br.readLine());
            x[i] = Integer.parseInt(st.nextToken());
            y[i] = Integer.parseInt(st.nextToken());
        }

        final int INF = Integer.MAX_VALUE;
        int[] dist = new int[N];
        boolean[] inTree = new boolean[N];

        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[0] = 0; // 0부터 시작
        long total = 0;

        for(int i=0;i<N;i++){
            int u = -1;
            for(int j=0;j<N;j++){
                if(!inTree[j] && (u==-1 || dist[j]<dist[u])){
                    u = j;
                }
            }

            if(dist[u] == Integer.MAX_VALUE){
                System.out.println(-1);
                return;
            }
            inTree[u] = true;
            total += dist[u];

            for(int v = 0;v<N;v++){
                if(inTree[v]) continue;
                int dx = x[u] - x[v];
                int dy = y[u] - y[v];
                int cost = dx * dx + dy * dy;
                if(cost >= C && cost < dist[v]){
                    dist[v] = cost;
                }
            }

        }
        System.out.println(total);


        



    }
}