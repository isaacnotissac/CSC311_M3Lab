package org.example.csc311_m3lab;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class HelloController {
    @FXML
    private Label welcomeText;

    //Text fields for the inputs and ouputs
    @FXML
    private TextField textField;
    @FXML
    private TextField textField2;
    @FXML
    private TextField textField3;
    @FXML
    private TextField textField4;
    @FXML
    private TextField textField5;


    //labels to go next to the text fields
    @FXML
    private Label textLabel;
    @FXML
    private Label textLabel2;
    @FXML
    private Label textLabel3;
    @FXML
    private Label textLabel4;
    @FXML
    private Label textLabel5;



    @FXML
    protected void onCalculateButtonClick() throws IOException {
        try{
            double interestRate =  Double.parseDouble(textField.getText());
            double numYears =  Integer.parseInt(textField2.getText());
            double loanAmt =  Integer.parseInt(textField3.getText());

            double numMonths = numYears * 12;

            double monthlyPmt;
            double totalPmt;

            monthlyPmt = loanAmt*((Math.pow((1 +(interestRate/12)), numMonths))/((Math.pow((1+interestRate/12),numMonths))-1) );
            totalPmt = numMonths*monthlyPmt;

            textField4.setText("$"+monthlyPmt);
            textField5.setText("$"+totalPmt);



            
        }
        catch(NumberFormatException e){
            textField.setText("Please enter a number");
            textField2.setText("Please enter a number");
            textField3.setText("Please enter a number");
        }
    }
}
