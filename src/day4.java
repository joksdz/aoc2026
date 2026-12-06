import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
public class day4 {


public static void solve(String str){
    int sum = 0;
    //the only diff between part1 and 2 is that string here is a one long string where as for the fisrt it was an array of strings and so same solution just one less loop
    boolean passed = false;

        int p =1;
        for(;p<str.length();p++){
            passed = true;
        for(int i=0;i+p<str.length();i++){
            if(str.charAt(i)=='?')continue;
            for(int k = 1 ;i+k*p<str.length();k++){
                if(str.charAt(i+k*p)== '?'){continue;}
                if(str.charAt(i) !=str.charAt(i+k*p)){
                    passed=false;
                    break;
                }


            }
            if(!passed)break;

        }
        if(passed){break;}

        }
        System.out.println(p);





}

public static void main(String[] args) throws Exception {
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://adventofcode.com/2026/day/4/input"))
            .header("Cookie", "session=")
            .GET()
            .build();


    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
    String input = response.body().replaceAll("\\R", "");//change this for part1 to give u array of lines
    solve(input);





}
}
