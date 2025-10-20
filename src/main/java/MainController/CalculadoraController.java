package MainController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class CalculadoraController {

    @FXML
    private Button btn0;

    @FXML
    private Button btn1;

    @FXML
    private Button btn2;

    @FXML
    private Button btn3;

    @FXML
    private Button btn4;

    @FXML
    private Button btn5;

    @FXML
    private Button btn6;

    @FXML
    private Button btn7;

    @FXML
    private Button btn8;

    @FXML
    private Button btn9;

    @FXML
    private Button btnDivisao;

    @FXML
    private Button btnMais;

    @FXML
    private Button btnMenos;

    @FXML
    private Button btnReset;

    @FXML
    private Button btnResultado;

    @FXML
    private Button btnVezes;

    @FXML
    private Button btnVirgula;

    @FXML
    private Label lblResult;

    String num1= new String();

    String num2= new String();

    boolean isFirst = true;

    String operation;

    double result = 0;

    @FXML
    public void initialize(){
        btn0.setOnAction(e ->{
            if(isFirst == true){
            num1 +="0";
            lblResult.setText(num1);
            }else{
            num2 +="0";
            lblResult.setText(num2);
            }
        });

        btn1.setOnAction(e ->{
            if(isFirst == true){
                num1 +="1";
                lblResult.setText(num1);
                }else{
                num2 +="1";
                lblResult.setText(num2);
                }
        });

        btn2.setOnAction(e ->{
            if(isFirst == true){
                num1 +="2";
                lblResult.setText(num1);
                }else{
                num2 +="2";
                lblResult.setText(num2);
                }
        });

        btn3.setOnAction(e ->{
            if(isFirst == true){
                num1 +="3";
                lblResult.setText(num1);
                }else{
                num2 +="3";
                lblResult.setText(num2);
                }
        });

        btn4.setOnAction(e ->{
            if(isFirst == true){
                num1 +="4";
                lblResult.setText(num1);
                }else{
                num2 +="4";
                lblResult.setText(num2);
                }
        });

        btn5.setOnAction(e ->{
            if(isFirst == true){
                num1 +="5";
                lblResult.setText(num1);
                }else{
                num2 +="5";
                lblResult.setText(num2);
                }
        });

        btn6.setOnAction(e ->{
            if(isFirst == true){
                num1 +="6";
                lblResult.setText(num1);
                }else{
                num2 +="6";
                lblResult.setText(num2);
                }
        });

        btn7.setOnAction(e ->{
            if(isFirst == true){
                num1 +="7";
                lblResult.setText(num1);
                }else{
                num2 +="7";
                lblResult.setText(num2);
                }
        });

        btn8.setOnAction(e ->{
            if(isFirst == true){
                num1 +="8";
                lblResult.setText(num1);
                }else{
                num2 +="8";
                lblResult.setText(num2);
                }
        });

        btn9.setOnAction(e ->{
            if(isFirst == true){
                num1 +="9";
                lblResult.setText(num1);
                }else{
                num2 +="9";
                lblResult.setText(num2);
                }
        });

        btnMais.setOnAction(e ->{
            if(isFirst == true){
            operation = "+";
            isFirst = false;
            lblResult.setText("0");
            }
        });

        btnMenos.setOnAction(e ->{
            if(isFirst == true){
            operation = "-";
            isFirst = false;
            lblResult.setText("0");
            }
        });

        btnVezes.setOnAction(e ->{
            if(isFirst == true){
            operation = "x";
            isFirst = false;
            lblResult.setText("0");
            }
        });

        btnDivisao.setOnAction(e ->{
            if(isFirst == true){
            operation = "/";
            isFirst = false;
            lblResult.setText("0");
            }
        });

        btnVirgula.setOnAction(e ->{
            if(isFirst == true){
                if(num1.indexOf(",")==-1){
                    num1+=".";
                    lblResult.setText(num1);
                }
            }else{
                if(num2.indexOf(",")==-1){
                    num2+=".";
                    lblResult.setText(num2);
                }
            }
        });

        btnReset.setOnAction(e ->{
            num1 = "";
            num2 = "";
            lblResult.setText("0");
            isFirst =true;
        });

        btnResultado.setOnAction(e ->{
            if(isFirst==false){
                double numero1 = Double.parseDouble(num1);
                double numero2 = Double.parseDouble(num2);

                switch (operation){
                case "+":
                    result = numero1 + numero2;
                    break;
                case "-":
                    result = numero1 - numero2;
                    break;
                case "x":
                    result = numero1 * numero2;
                    break;
                case "/":
                    result = numero1 / numero2;
                    break;
                }


                lblResult.setText(Double.toString(result));
                isFirst = true;



            }
        });
    }


}

