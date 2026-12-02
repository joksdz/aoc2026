import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;

public class day1 {
    public static void  solve(int[] numbers){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            if(!map.containsKey(numbers[i])){
                map.put(numbers[i],1);
            }else{
                map.put(numbers[i],map.get(numbers[i])+1);
            }
        }
        int mult = 1;

        for(int i=1;i<=3;i++){
            int min = 210000;
            int key=0;
            for(int j :  map.keySet()){
                if(map.get(j)<min){//for part one it was a max inited with 0 and we do > instead ,
                    min = map.get(j);
                    key = j;
                }

            }
            map.remove(key);
            mult *= key;
        }
        System.out.println(mult);


    }
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://adventofcode.com/2026/day/1/input"))
                .header("Cookie", "session=")
                .GET()
                .build();


        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        int[] numbers = response.body()
                .lines()
                .filter(line -> !line.isBlank())
                .mapToInt(Integer::parseInt)
                .toArray();
        solve(numbers);




    }
}
