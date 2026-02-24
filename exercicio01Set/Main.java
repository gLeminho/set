import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        Set<User> users = new HashSet<>();

        System.out.println("Qual o nome do arquivo?");
        String filePath = scn.nextLine();
        
        File path = new File(filePath);


        try (BufferedReader br = new BufferedReader(new FileReader(path))){
            String item = br.readLine();

            while (item != null) {
                String[] fields = item.split(" ");
                users.add(new User(fields[0],OffsetDateTime.parse(fields[1])));

                item = br.readLine();
            }


            System.out.println(users.size());
            scn.close();
            
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}
