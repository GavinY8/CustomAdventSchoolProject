import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

public class inputGen {
    public static void main(String[] args) {
        int interest = 0;
        int randomLetter = 0;
        String line = "";

        for (int i = 0; i < 1000; i++) {
            randomLetter = (int)(Math.random()*5);
            switch (randomLetter) {
                case 0:
                    line += "W";
                    break;
                case 1:
                    line += "M";
                    break;
                case 2:
                    line += "P";
                    break;
                case 3:
                    line += "C";
                    break;
                case 4:
                    line += "Y";
                    break;
            }
            
            line += (int)(Math.random()*100001);

            interest = (int)(Math.random()*2);
            if (interest == 0 && randomLetter != 4) {
                line += "I";
            }

            line += "\n";
        }

        //removes the last empty line
        line = line.substring(0, line.length()-1);

        try {
            FileWriter file = new FileWriter("input.txt");
            file.write(line);
            file.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}