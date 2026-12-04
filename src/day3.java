import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class day3 {


    public static void solve(String[] input) {

       /* int count=0; //PART 1
        int dist =0;
        for(int i = 0; i < input.length; i++){

            for(int j = 0; j < input[i].length(); j++){

            if(input[i].charAt(j) ==  '#'){

                for(int k = j+1; k < input[i].length(); k++){
                    if(input[i].charAt(k) ==  '#'){
                        dist = k-j;
                        if(i+dist < input.length){j++){

                            if(input[i].charAt(j) ==  '#'){

                                if(input[i+dist].charAt(j) ==  '#' && input[i+dist].charAt(k) ==  '#' ){
                                count++;

                            }
                        }else break;
                    }
                }

            }
             }
        }
        IO.print(count);

        */

        //PART 2
        int deltax=0;
        int deltay=0;
        int newx=0;
        int newy=0;
        int count = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length(); j++) {
                if (input[i].charAt(j) == '#') {
                    for(int l =i; l<input.length; l++){
                        for(int k = j+1 ;k<input[l].length(); k++){
                            if(input[l].charAt(k) == '#' && !(k==j &&l==i)){
                                deltax = k-j;
                                deltay = l-i;
                                newx = j+ deltay;
                                newy= i-deltax;
                                if(!(newx >= input[i].length() ||newx < 0 ||newy <0 ||  newy >= input.length ||newx+deltax >=input[i].length() || newy+deltay >=input.length || newy+deltay <0 || newx+deltax <0) ){
                                    if(input[newy].charAt(newx) == '#' && input[newy+deltay].charAt(newx+deltax)=='#'){
                                        count++;


                                    }
                                }
                            }
                        }
                    }


                }
            }
        }
        IO.print(count);
    }

    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://adventofcode.com/2026/day/3/input"))
                .header("Cookie", "session=")
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String[] input = response.body().lines().filter(line -> !line.isBlank()).toArray(String[]::new);
        solve(input);
    }
}