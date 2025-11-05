package com.crypto.ui;

import com.crypto.service.SymmetricEncryption;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javax.crypto.SecretKey;

public class SymmetricPanel extends VBox {
    
    private TextArea inputText;
    private TextArea outputText;
    private TextField keyField;
    private SecretKey currentKey;
    
    public SymmetricPanel() {
        initializeUI();
    }
    
    private void initializeUI() {
        setPadding(new Insets(20));
        setSpacing(15);
        
        Label titleLabel = new Label("AES Symmetric Encryption");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        Label descLabel = new Label("Uses AES-128 with CBC mode for secure symmetric encryption.");
        descLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");
        
        HBox keyBox = new HBox(10);
        keyBox.setAlignment(Pos.CENTER_LEFT);
        Label keyLabel = new Label("Secret Key:");
        keyLabel.setPrefWidth(100);
        keyField = new TextField();
        keyField.setPromptText("Click 'Generate Key' or paste an existing key");
        keyField.setPrefWidth(400);
        Button generateKeyBtn = new Button("Generate Key");
        generateKeyBtn.setOnAction(e -> generateKey());
        keyBox.getChildren().addAll(keyLabel, keyField, generateKeyBtn);
        
        Label inputLabel = new Label("Input Message:");
        inputText = new TextArea();
        inputText.setPromptText("Enter the message to encrypt or decrypt...");
        inputText.setPrefRowCount(5);
        inputText.setWrapText(true);
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        Button encryptBtn = new Button("Encrypt");
        encryptBtn.setPrefWidth(120);
        encryptBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        encryptBtn.setOnAction(e -> encrypt());
        
        Button decryptBtn = new Button("Decrypt");
        decryptBtn.setPrefWidth(120);
        decryptBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        decryptBtn.setOnAction(e -> decrypt());
        
        Button clearBtn = new Button("Clear");
        clearBtn.setPrefWidth(120);
        clearBtn.setOnAction(e -> clear());
        
        buttonBox.getChildren().addAll(encryptBtn, decryptBtn, clearBtn);
        
        Label outputLabel = new Label("Output:");
        outputText = new TextArea();
        outputText.setEditable(false);
        outputText.setPrefRowCount(5);
        outputText.setWrapText(true);
        outputText.setStyle("-fx-control-inner-background: #f5f5f5;");
        
        getChildren().addAll(
            titleLabel, descLabel, new Separator(),
            keyBox, inputLabel, inputText,
            buttonBox, outputLabel, outputText
        );
    }
    
    private void generateKey() {
        try {
            currentKey = SymmetricEncryption.generateKey();
            keyField.setText(SymmetricEncryption.keyToString(currentKey));
            showInfo("Key Generated", "New AES-128 key generated successfully!");
        } catch (Exception e) {
            showError("Key Generation Error", e.getMessage());
        }
    }
    
    private void encrypt() {
        try {
            String key = keyField.getText().trim();
            if (key.isEmpty()) {
                showError("Missing Key", "Please generate or enter a secret key.");
                return;
            }
            
            String input = inputText.getText().trim();
            if (input.isEmpty()) {
                showError("Missing Input", "Please enter a message to encrypt.");
                return;
            }
            
            currentKey = SymmetricEncryption.stringToKey(key);
            String encrypted = SymmetricEncryption.encrypt(input, currentKey);
            outputText.setText(encrypted);
            
        } catch (Exception e) {
            showError("Encryption Error", "Failed to encrypt: " + e.getMessage());
        }
    }
    
    private void decrypt() {
        try {
            String key = keyField.getText().trim();
            if (key.isEmpty()) {
                showError("Missing Key", "Please generate or enter a secret key.");
                return;
            }
            
            String input = inputText.getText().trim();
            if (input.isEmpty()) {
                showError("Missing Input", "Please enter encrypted text to decrypt.");
                return;
            }
            
            currentKey = SymmetricEncryption.stringToKey(key);
            String decrypted = SymmetricEncryption.decrypt(input, currentKey);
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
