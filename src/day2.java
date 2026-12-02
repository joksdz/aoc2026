import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
public static void solve(String input){
    Map<Character,Integer> pos = new HashMap<>();
    StringBuilder sb = new StringBuilder(input);
    pos.put('r', 0);
    pos.put('o', 1);
    pos.put('y', 2);
    pos.put('g', 3);
    pos.put('b', 4);
    pos.put('v', 5);
    int dist= 0;
    char target ;
    //broyyy
   /* Part 1:
    for(int i  = 0; i < input.length(); i++){
        target = input.charAt(i);
        if(target == current){
            dist+=6;
        }else {
            dist += (pos.get(target) - pos.get(current) + 6) % 6;
        }
        current = target;
    }*/
    //part2
        char current='r';
        while (!sb.isEmpty()) {
            int max=0;

            target = sb.charAt(0);
            int posi=0;
            for(int j=0 ;j < sb.length();j++){
                if(sb.charAt(j) == current){
                    max = 6;
                    target = sb.charAt(j);
                    posi= j;
                    break;
                }
                if((pos.get(sb.charAt(j)) - pos.get(current) + 6) % 6> max  ){
                        max =(pos.get(sb.charAt(j)) - pos.get(current) + 6)%6;
                    target = sb.charAt(j);
                    posi= j;
                }
            }
            dist+=max;
            current = target;
            sb.deleteCharAt(posi);
        }
    IO.print(dist);
}

public static void main(String[] args) throws Exception {
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://adventofcode.com/2026/day/2/input"))
            .header("Cookie", "session=")
            .GET()
            .build();
    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    String input  = response.body().toString().trim();
    System.out.println(input);
    solve(input);
}
