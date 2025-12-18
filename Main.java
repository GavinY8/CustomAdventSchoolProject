import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("input.txt");
        Scanner s = new Scanner(f);
        
        //% of price increase
        int wi = 0;
        int mi = 0;
        int pi = 0;
        int ci = 0;

        //total cost with price increase
        double wt = 0;
        double mt = 0;
        double pt = 0;
        double ct = 0;
        double yt = 0;

        //random variables
        String qwe = "";
        String first = "";
        double ans = 0;
        String temp = "";

        while (s.hasNext()) {
             qwe = s.next();
             first = qwe.substring(0, 1);
             //finds % of price increase
             if (qwe.substring(qwe.length()-1, qwe.length()).equals("I")) {
                switch(first) {
                    case "W":
                        wi++;
                        break;
                    case "M":
                        mi++;
                        break;
                    case "P":
                        pi++;
                        break;
                    case "C":
                        ci++;
                        break;
                }
                temp = qwe.substring(1, qwe.length()-1);
             } else {
                temp = qwe.substring(1);
             }
             
            //finds total costs
            switch(first) {
                case "W":
                    wt += Double.parseDouble(temp);
                    break;
                case "M":
                    mt += Double.parseDouble(temp);
                    break;
                case "P":
                    pt += Double.parseDouble(temp);
                    break;
                case "C":
                    ct += Double.parseDouble(temp) ;
                    break;
                case "Y":
                    yt += Double.parseDouble(temp);
                    break;
            }
        }

        //adding up costs and rounding
        ans = ((wt * (1.0 + wi/100.0)) + (mt * (1.0 + mi/100.0)) + (pt * (1.0 + pi/100.0)) + (ct * (1.0 + ci/100.0) + yt));
        System.out.println(String.format("%.2f", ans));
    }
}