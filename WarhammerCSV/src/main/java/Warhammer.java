import warhammer.csv.CSVModel;
import warhammer.csv.Reader;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;



public class Warhammer {

    public void main() throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("search: ");

        String searchInput = scanner.next();

        List<CSVModel> result = Reader.searchByName(searchInput);

        for (CSVModel model : result) {
            System.out.println("---");
            System.out.println(model.getId());
            System.out.println(model.getLink());
            System.out.println(model.getName());
            System.out.println(model.getLegend());
        }
      scanner.close();

    }


}
