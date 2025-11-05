package com.crypto.ui;

import com.crypto.service.AsymmetricEncryption;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;

public class AsymmetricPanel extends VBox {
    
    private TextArea publicKeyArea;
    private TextArea privateKeyArea;
    private TextArea inputText;
    private TextArea outputText;
    private KeyPair currentKeyPair;
    
    public AsymmetricPanel() {
        initializeUI();
    }
    
    private void initializeUI() {
        setPadding(new Insets(20));
        setSpacing(15);
        
        Label titleLabel = new Label("RSA Asymmetric Encryption");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        Label descLabel = new Label("Uses RSA-2048 for secure asymmetric encryption with public/private key pairs.");
        descLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");
        
        HBox keyGenerationBox = new HBox(10);
        keyGenerationBox.setAlignment(Pos.CENTER);
        Button generateKeysBtn = new Button("Generate Key Pair");
        generateKeysBtn.setPrefWidth(150);
        generateKeysBtn.setStyle("-fx-background-color: #9C27B0; -fx-text-fill: white;");
        generateKeysBtn.setOnAction(e -> generateKeyPair());
        keyGenerationBox.getChildren().add(generateKeysBtn);
        
        GridPane keysGrid = new GridPane();
        keysGrid.setHgap(10);
        keysGrid.setVgap(10);
        
        Label publicKeyLabel = new Label("Public Key:");
        publicKeyLabel.setStyle("-fx-font-weight: bold;");
        publicKeyArea = new TextArea();
        publicKeyArea.setPromptText("Generate a key pair to see the public key...");
        publicKeyArea.setPrefRowCount(3);
        publicKeyArea.setWrapText(true);
        
        Label privateKeyLabel = new Label("Private Key:");
        privateKeyLabel.setStyle("-fx-font-weight: bold;");
        privateKeyArea = new TextArea();
        privateKeyArea.setPromptText("Generate a key pair to see the private key...");
        privateKeyArea.setPrefRowCount(3);
        privateKeyArea.setWrapText(true);
        
        keysGrid.add(publicKeyLabel, 0, 0);
        keysGrid.add(publicKeyArea, 0, 1);
        keysGrid.add(privateKeyLabel, 1, 0);
        keysGrid.add(privateKeyArea, 1, 1);
        
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        keysGrid.getColumnConstraints().addAll(col1, col2);
        
        Label inputLabel = new Label("Input Message:");
        inputText = new TextArea();
        inputText.setPromptText("Enter the message to encrypt or decrypt...");
        inputText.setPrefRowCount(4);
        inputText.setWrapText(true);
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        Button encryptBtn = new Button("Encrypt (Public Key)");
        encryptBtn.setPrefWidth(160);
        encryptBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        encryptBtn.setOnAction(e -> encrypt());
        
        Button decryptBtn = new Button("Decrypt (Private Key)");
        decryptBtn.setPrefWidth(160);
        decryptBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        decryptBtn.setOnAction(e -> decrypt());
        
        Button clearBtn = new Button("Clear");
        clearBtn.setPrefWidth(120);
        clearBtn.setOnAction(e -> clear());
        
        buttonBox.getChildren().addAll(encryptBtn, decryptBtn, clearBtn);
        
        Label outputLabel = new Label("Output:");
        outputText = new TextArea();
        outputText.setEditable(false);
        outputText.setPrefRowCount(4);
        outputText.setWrapText(true);
        outputText.setStyle("-fx-control-inner-background: #f5f5f5;");
        
        getChildren().addAll(
            titleLabel, descLabel, new Separator(),
            keyGenerationBox, keysGrid, 
            inputLabel, inputText,
            buttonBox, outputLabel, outputText
        );
    }
    
    private void generateKeyPair() {
        try {
            currentKeyPair = AsymmetricEncryption.generateKeyPair();
            publicKeyArea.setText(AsymmetricEncryption.publicKeyToString(currentKeyPair.getPublic()));
            privateKeyArea.setText(AsymmetricEncryption.privateKeyToString(currentKeyPair.getPrivate()));
            showInfo("Key Pair Generated", "RSA-2048 key pair generated successfully!");
        } catch (Exception e) {
            showError("Key Generation Error", e.getMessage());
        }
    }
    
    private void encrypt() {
        try {
            String publicKeyStr = publicKeyArea.getText().trim();
            if (publicKeyStr.isEmpty()) {
                showError("Missing Key", "Please generate a key pair or enter a public key.");
                return;
            }
            
            String input = inputText.getText().trim();
            if (input.isEmpty()) {
                showError("Missing Input", "Please enter a message to encrypt.");
                return;
            }
            
            PublicKey publicKey = AsymmetricEncryption.stringToPublicKey(publicKeyStr);
            String encrypted = AsymmetricEncryption.encrypt(input, publicKey);
            outputText.setText(encrypted);
            
        } catch (Exception e) {
            showError("Encryption Error", "Failed to encrypt: " + e.getMessage());
        }
    }
    
    private void decrypt() {
        try {
            String privateKeyStr = privateKeyArea.getText().trim();
            if (privateKeyStr.isEmpty()) {
                showError("Missing Key", "Please generate a key pair or enter a private key.");
                return;
            }
            
            String input = inputText.getText().trim();
            if (input.isEmpty()) {
                showError("Missing Input", "Please enter encrypted text to decrypt.");
                return;
            }
            
            PrivateKey privateKey = AsymmetricEncryption.stringToPrivateKey(privateKeyStr);
            String decrypted = AsymmetricEncryption.decrypt(input, privateKey);
            outputText.setText(decrypted);
            
        } catch (Exception e) {
            showError("Decryption Error", "Failed to decrypt: " + e.getMessage());
        }
    }
    
    private void clear() {
        inputText.clear();
        outputText.clear();
    }
    
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showInfo(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
