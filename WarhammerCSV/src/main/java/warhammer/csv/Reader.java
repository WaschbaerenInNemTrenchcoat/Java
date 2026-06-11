package warhammer.csv;

import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class Reader {

    private static final String CSV_FOLDER = "/home/erik/java/WarhammerCSV/Datasheets_standard.csv";
    private static final String STATS_CSV_FOLDER = "/home/erik/java/WarhammerCSV/Datasheets_models_standard.csv"; // NEU

    public static List<CSVModel> searchByName(String name) throws FileNotFoundException {
        System.out.println("Search by:" + name);

        FileReader fileReader = new FileReader(CSV_FOLDER);
        CSVReader csvReader = new CSVReader(fileReader);

        List<CSVModel> beans = new CsvToBeanBuilder<CSVModel>(csvReader)
                .withType(CSVModel.class)
                .withIgnoreLeadingWhiteSpace(true)
                .build()
                .parse();

        List<CSVModel> filteredResults = beans.stream()
                .filter(x -> x.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();

        FileReader statsFileReader = new FileReader(STATS_CSV_FOLDER);
        CSVReader statsCsvReader = new CSVReader(statsFileReader);
        List<StatsModel> statsBeans = new CsvToBeanBuilder<StatsModel>(statsCsvReader)
                .withType(StatsModel.class)
                .withIgnoreLeadingWhiteSpace(true)
                .build()
                .parse();

        for (CSVModel model : filteredResults) {
            statsBeans.stream()
                    .filter(stat -> stat.getDatasheetId().equals(model.getId()))
                    .findFirst()
                    .ifPresent(stat -> {
                        model.setM(stat.getM());
                        model.setT(stat.getT());
                        model.setSv(stat.getSv());
                        model.setW(stat.getW());
                        model.setLd(stat.getLd());
                        model.setOc(stat.getOc());
                    });
        }

        return filteredResults;
    }
}