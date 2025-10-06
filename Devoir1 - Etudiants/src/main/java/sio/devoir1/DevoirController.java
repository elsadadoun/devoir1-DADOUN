package sio.devoir1;

import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import sio.devoir1.models.Plat;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;
import javafx.scene.input.MouseEvent;

public class DevoirController implements Initializable {

    private HashMap<String, ArrayList<Plat>> lesPlats;
    private HashMap<String,HashMap<String, ArrayList<Plat>>> lesCartes;
    Alert alert;
    @FXML
    private ListView lvCategories;
    @FXML
    private ListView lvMenus;
    @FXML
    private ListView lvCartes;
    @FXML
    private TableColumn tcNomPlat;
    @FXML
    private TableView<Plat> tvPlats;
    @FXML
    private TableColumn tcPrixPlat;
    @FXML
    private Button btnAjouter;
    @FXML
    private TreeView tvCartes;
    @FXML
    private ImageView img1;
    @FXML
    private ImageView img3;
    @FXML
    private ImageView img2;
    @FXML
    private Pane pane1;
    @FXML
    private Pane pane2;
    @FXML
    private Pane pane3;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // A ne pas effacer
        lesPlats = new HashMap<>();
        lesCartes = new HashMap<>();
        alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Choix incorrect");
        alert.setHeaderText("");
        // On charge les données
        downloadDatas();

        // Pour que les images prennent toute la largeur et hauteur de chaque Pane
        img1.fitWidthProperty().bind(pane1.widthProperty());
        img1.fitHeightProperty().bind(pane1.heightProperty());
        img1.setPreserveRatio(false);

        img2.fitWidthProperty().bind(pane2.widthProperty());
        img2.fitHeightProperty().bind(pane2.heightProperty());
        img2.setPreserveRatio(false);

        img3.fitWidthProperty().bind(pane3.widthProperty());
        img3.fitHeightProperty().bind(pane3.heightProperty());
        img3.setPreserveRatio(false);

        tcNomPlat.setCellValueFactory(new PropertyValueFactory<>("nom"));
        tcPrixPlat.setCellValueFactory(new PropertyValueFactory<>("prix"));

        lvCartes.getItems().addAll("Carte d'hiver","Carte de printemps","Carte de noël");
        lvMenus.getItems().addAll("Menu BIO","Menu VIP","Menu enfant","Menu végétarien");


        // A vous de jouer pour remplir le ListView avec les catégories

        lvCategories.getItems().addAll(lesPlats.keySet());

        tvCartes.setShowRoot(false);




    }

    // Permet de charger les données dans la HashMap "lesPlats"
    public void downloadDatas()
    {
        // A ne pas effacer
        // Entrées
        ArrayList<Plat> entrees = new ArrayList<>();
        entrees.add(new Plat("Salade César", 5.50,"/Images/Image1.jpg"));
        entrees.add(new Plat("Soupe à l’oignon", 4.00,"/Images/Image2.jpg"));
        entrees.add(new Plat("Bruschetta", 3.80,"/Images/Image3.jpg"));
        entrees.add(new Plat("Carpaccio de bœuf", 6.50,"/Images/Image4.jpg"));
        entrees.add(new Plat("Assiette de charcuterie", 7.00,"/Images/Image5.jpg"));
        entrees.add(new Plat("Œufs mimosa", 4.20,"/Images/Image6.jpg"));
        entrees.add(new Plat("Salade de chèvre chaud", 5.90,"/Images/Image7.jpg"));
        entrees.add(new Plat("Tapenade avec toasts", 3.50,"/Images/Image8.jpg"));

        // Plats principaux
        ArrayList<Plat> plats = new ArrayList<>();
        plats.add(new Plat("Steak frites", 12.50,"/Images/Image9.jpg"));
        plats.add(new Plat("Poulet rôti", 11.00,"/Images/Image10.jpg"));
        plats.add(new Plat("Lasagnes", 10.50,"/Images/Image11.jpg"));
        plats.add(new Plat("Pizza Margherita", 9.90,"/Images/Image12.jpg"));
        plats.add(new Plat("Bœuf bourguignon", 13.50,"/Images/Image13.jpg"));
        plats.add(new Plat("Couscous royal", 14.00,"/Images/Image14.jpg"));
        plats.add(new Plat("Risotto aux champignons", 11.50,"/Images/Image15.jpg"));
        plats.add(new Plat("Poisson grillé", 12.80,"/Images/Image16.jpg"));

        // Desserts
        ArrayList<Plat> desserts = new ArrayList<>();
        desserts.add(new Plat("Tiramisu", 4.50,"/Images/Image17.jpg"));
        desserts.add(new Plat("Crème brûlée", 4.20,"/Images/Image18.jpg"));
        desserts.add(new Plat("Mousse au chocolat", 3.90,"/Images/Image19.jpg"));
        desserts.add(new Plat("Profiteroles", 5.20,"/Images/Image20.jpg"));
        desserts.add(new Plat("Île flottante", 4.00,"/Images/Image21.jpg"));
        desserts.add(new Plat("Tarte aux pommes", 4.80,"/Images/Image22.jpg"));
        desserts.add(new Plat("Fondant au chocolat", 5.50,"/Images/Image23.jpg"));
        desserts.add(new Plat("Panna cotta aux fruits rouges", 4.70,"/Images/Image24.jpg"));

        // Remplissage de la HashMap
        lesPlats.put("Entrées", entrees);
        lesPlats.put("Plats", plats);
        lesPlats.put("Desserts", desserts);
    }

    @FXML
    public void lvCategoriesClicked(Event event) {
        // A vous de jouer pour afficher les plats de la catégorie sélectionnée
        String objetSelectionne = lvCategories.getSelectionModel().getSelectedItem().toString();
        ArrayList<Plat> mesPlats = lesPlats.get(objetSelectionne);

        tvPlats.setItems(FXCollections.observableArrayList(mesPlats));

    }

    @FXML
    public void btnAjouterClicked(Event event)
    {
        if (lvCategories.getSelectionModel().getSelectedItem() == null)
        {
            alert.setContentText("Veuillez choisir une catégorie");
            alert.showAndWait();
            return;
        }
        else if (tvPlats.getSelectionModel().getSelectedItem() == null)
        {
            alert.setContentText("Veuillez choisir un plat");
            alert.showAndWait();
            return;
        }
        else if (lvCartes.getSelectionModel().getSelectedItem() == null)
        {
            alert.setContentText("Veuillez choisir une carte");
            alert.showAndWait();
            return;
        }
        else if (lvMenus.getSelectionModel().getSelectedItem() == null)
        {
            alert.setContentText("Veuillez choisir un menu");
            alert.showAndWait();
            return;
        }

        Plat platSelectionne = tvPlats.getSelectionModel().getSelectedItem();

        if (platSelectionne == null)
        {
            alert.setContentText("Veuillez choisir un plat");
        }

        String carte = lvCartes.getSelectionModel().getSelectedItem().toString();
        String menu  = lvMenus.getSelectionModel().getSelectedItem().toString();

        if (!lesCartes.containsKey(carte)) {
            lesCartes.put(carte, new HashMap<>());
        }
        if (!lesCartes.get(carte).containsKey(menu)) {
            lesCartes.get(carte).put(menu, new ArrayList<>());
        }
        ArrayList<Plat> platsMenu = lesCartes.get(carte).get(menu);

        if (platsMenu.size() >= 3)
        {
            alert.setContentText("Il existe déjà trois plats pour ce menu");
            alert.showAndWait();
            return;
        }

        platsMenu.add(platSelectionne);

        afficherLesCartes();

        // A vous de jouer pour vérfiier les infos et remplir la HashMap "lesCartes"
    }

    public void afficherLesCartes()
    {
        TreeItem<String> root = new TreeItem<>();
        root.setExpanded(true);

        for (String nomCarte : lesCartes.keySet())
        {
            TreeItem<String> noeudCarte = new TreeItem<>(nomCarte);
            noeudCarte.setExpanded(true);

            HashMap<String, ArrayList<Plat>> menus = lesCartes.get(nomCarte);
            for (String nomMenu : menus.keySet())
            {
                ArrayList<Plat> platsDuMenu = menus.get(nomMenu);

                double totalPrix = 0.0;
                for (Plat plat : platsDuMenu) {
                    totalPrix += plat.getPrix();
                }

                String libelleMenu = nomMenu + " - " + String.format("%.2f€", totalPrix);
                TreeItem<String> noeudMenu = new TreeItem<>(libelleMenu);
                noeudMenu.setExpanded(true);

                for (Plat plat : platsDuMenu)
                {
                    TreeItem<String> noeudPlat =
                            new TreeItem<>(plat.getNom() + " - " + String.format("%.2f€", plat.getPrix()));
                    noeudMenu.getChildren().add(noeudPlat);
                }
                noeudCarte.getChildren().add(noeudMenu);
            }
            root.getChildren().add(noeudCarte);
        }

        tvCartes.setRoot(root);
    }

    @FXML
    private void tvCartesClicked(MouseEvent event) {
        // A ne pas effacer
        img1.setImage(null);
        img2.setImage(null);
        img3.setImage(null);

        TreeItem noeudSelectionne = (TreeItem) tvCartes.getSelectionModel().getSelectedItem();


//        afficherImagesMenu();
    }

    private void afficherImagesMenu(java.util.List<Plat> plats) {
        img1.setImage(null);
        img2.setImage(null);
        img3.setImage(null);

        if (plats == null || plats.size() != 3) return;

        try {
            img1.setImage(new Image(getClass().getResourceAsStream(plats.get(0).getUrlImage())));
            img2.setImage(new Image(getClass().getResourceAsStream(plats.get(1).getUrlImage())));
            img3.setImage(new Image(getClass().getResourceAsStream(plats.get(2).getUrlImage())));
        } catch (Exception ignore) {  }
    }}
