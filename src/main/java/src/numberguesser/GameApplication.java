package src.numberguesser;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.awt.*;
import java.io.FileInputStream;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class GameApplication extends Application {
    public int randomNumber;
    private int compteur = 1;
    @Override
    public void start(Stage primaryStage) throws Exception {

        Random rand = new Random();
        randomNumber = rand.nextInt(1,11);
        int nombreEssais = 0;
        Boolean trouver = false;
        FileInputStream inputstream = new FileInputStream("src/main/java/src/numberguesser/guess.png");
         Image image = new Image(inputstream);
        ImageView imageView = new ImageView(image);
       imageView.setFitWidth(200);
        imageView.setFitHeight(200);
        Label feedback2 = new Label();
        Label feedback3 = new Label();
        Label titre = new Label("NUMBER GUESSER\n");
        titre.setStyle("-fx-font-size: 25;");
        Label champ = new Label("\nVeuillez entrez un nombre entre 1 et 10");
        TextField nombre = new TextField();
        nombre.setMaxWidth(250);
        Button ok = new Button("Cliquez");
        Button cancel = new Button("Supprimez");
        Button re = new Button("Rejouer");
        Button quitter = new Button("Quitter");

        BorderPane root = new BorderPane();
        root.setTop(titre);

        HBox hb = new HBox();
        hb.getChildren().addAll(ok,cancel);
        hb.setAlignment(Pos.CENTER);
        VBox vbox = new VBox();
        vbox.getChildren().addAll(titre,champ,nombre);
        vbox.setAlignment(Pos.CENTER);

        VBox vBoxFinal = new VBox();
        vBoxFinal.getChildren().addAll(root,vbox,hb,re,feedback2,feedback3,quitter,imageView);
        vBoxFinal.setAlignment(Pos.CENTER);
        AtomicInteger compteurEssaie = new AtomicInteger(0);
        ok.setOnAction((e) -> {

          try {
              int nb = Integer.parseInt(nombre.getText());

            if (compteur < 5) {
                if (0 < nb && nb <= 10) {
                    if (nb == randomNumber) {
                        champ.setText("Veuillez entrez un nombre entre 1 et 10");
                        feedback2.setText("Bravo tu as trouvé \uD83D\uDC4D");
                        feedback3.setText("En " + compteur + " essaie(s)");
                        ok.setDisable(true);
                        cancel.setDisable(true);
                        randomNumber = rand.nextInt(1, 11);
                    } else if (nb > randomNumber) {
                        feedback2.setText("Plus petit !");
                        compteur++;
                    } else if (nb < randomNumber) {
                        feedback2.setText("Plus grand !");
                        compteur++;
                    }
                } else {
                    feedback2.setText("Entrez un nombre entre 1 et 10");
                }
            }else{
                feedback2.setText("Tu as perdu \uD83D\uDC4E ! 5 tentatives ");
                ok.setDisable(true);
                cancel.setDisable(true);

              }
          } catch (Exception ex) {
              champ.setText("Entrez un nombre !");

          }


        });
        re.setOnAction((e) -> {
            nombre.clear();
            randomNumber = rand.nextInt(0,10);
            compteur = 1;
            feedback2.setText("");
            feedback3.setText("");
            ok.setDisable(false);
            cancel.setDisable(false);
        });

        cancel.setOnAction(e -> {
            nombre.clear();
        });
        quitter.setOnAction((e) -> {
            primaryStage.close();
        });
        Scene scene = new Scene(vBoxFinal,600,500);
        primaryStage.setTitle("Number Guesser");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();


    }

}
