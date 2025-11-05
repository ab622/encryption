package com.crypto;

import com.crypto.ui.AsymmetricPanel;
import com.crypto.ui.SymmetricPanel;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class CryptoApp extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        
        Tab symmetricTab = new Tab("Symmetric (AES)");
        symmetricTab.setContent(new SymmetricPanel());
        
        Tab asymmetricTab = new Tab("Asymmetric (RSA)");
        asymmetricTab.setContent(new AsymmetricPanel());
        
        tabPane.getTabs().addAll(symmetricTab, asymmetricTab);
        
        Scene scene = new Scene(tabPane, 900, 700);
        
        primaryStage.setTitle("Java Cryptographic Systems - AES & RSA");
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
