package warhammer.gui;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import warhammer.csv.CSVModel;
import warhammer.csv.Reader;
import javafx.scene.text.Text;
import java.util.List;

public class WarhammerGui extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField searchInput = new TextField();
        searchInput.setPromptText("Search by name: ");
        searchInput.setPrefWidth(250);

        Button searchButton = new Button("Search");

        TableView<CSVModel> table = new TableView<>();
        table.setPlaceholder(new Label("No datasheets found."));

        TableColumn<CSVModel, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<CSVModel, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<CSVModel, String> linkCol = new TableColumn<>("Link");
        linkCol.setCellValueFactory(new PropertyValueFactory<>("link"));

        TableColumn<CSVModel, String> legendCol = new TableColumn<>("Legend");
        legendCol.setCellValueFactory(new PropertyValueFactory<>("legend"));

        TableColumn<CSVModel, String> roleCol = new TableColumn<>("Role");
        roleCol.setCellValueFactory(new PropertyValueFactory<>("role"));

        TableColumn<CSVModel, String> faction_idCol= new TableColumn<>("Faction");
        faction_idCol.setCellValueFactory(new PropertyValueFactory<>("faction_id"));

        TableColumn<CSVModel, String> loadoutCol = new TableColumn<>("Loadout");
        loadoutCol.setCellValueFactory(new PropertyValueFactory<>("loadout"));

        TableColumn<CSVModel, String> mCol = new TableColumn<>("M");
        mCol.setCellValueFactory(new PropertyValueFactory<>("m"));

        TableColumn<CSVModel, String> tCol = new TableColumn<>("T");
        tCol.setCellValueFactory(new PropertyValueFactory<>("t"));

        TableColumn<CSVModel, String> svCol = new TableColumn<>("Sv");
        svCol.setCellValueFactory(new PropertyValueFactory<>("sv"));

        TableColumn<CSVModel, String> wCol = new TableColumn<>("W");
        wCol.setCellValueFactory(new PropertyValueFactory<>("w"));

        TableColumn<CSVModel, String> ldCol = new TableColumn<>("Ld");
        ldCol.setCellValueFactory(new PropertyValueFactory<>("ld"));

        TableColumn<CSVModel, String> ocCol = new TableColumn<>("OC");
        ocCol.setCellValueFactory(new PropertyValueFactory<>("oc"));

        table.getColumns().addAll(
                idCol, nameCol, faction_idCol, roleCol,
                mCol, tCol, svCol, wCol, ldCol, ocCol,
                loadoutCol, legendCol);

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        table.getColumns().addAll(idCol, nameCol, faction_idCol, roleCol, loadoutCol,legendCol, linkCol);

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        loadoutCol.setCellFactory(tc -> {
            TableCell<CSVModel, String> cell = new TableCell<>();
            Text text = new Text ();
            text.wrappingWidthProperty().bind(loadoutCol.widthProperty());

            text.textProperty().bind(cell.itemProperty());

            cell.setGraphic(text);

            cell.setPrefHeight(Control.USE_COMPUTED_SIZE);
            return cell;
        });

        legendCol.setCellFactory(tc -> {
            TableCell<CSVModel, String> cell = new TableCell<>();
            Text text = new Text();

            text.wrappingWidthProperty().bind(legendCol.widthProperty());

            text.textProperty().bind(cell.itemProperty());

            cell.setGraphic(text);

            cell.setPrefHeight(Control.USE_COMPUTED_SIZE);
            return cell;
        });

        VBox.setVgrow(table, javafx.scene.layout.Priority.ALWAYS);
        Runnable performSearch = () -> {
            String query = searchInput.getText();
            if (query != null && !query.trim().isEmpty()) {
                try {
                    List<CSVModel> results = Reader.searchByName(query);
                    table.setItems(FXCollections.observableArrayList(results));
                } catch (Exception ex) {
                    System.err.println("Error reading CSV: " + ex.getMessage());
                }
            } else {
                table.getItems().clear();
            }
        };

        searchButton.setOnAction(e -> performSearch.run());
        searchInput.setOnAction(e -> performSearch.run());

        HBox topBar = new HBox(10, searchInput, searchButton);
        VBox root = new VBox(15, topBar, table);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 700, 500);
        primaryStage.setTitle("40k Datasheet Viewer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}