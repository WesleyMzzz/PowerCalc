package br.ulbra.saolucas.powercalc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtPotencia, edtPreco, edtHora;
    TextView txtRes;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtNome = findViewById(R.id.edtNome);
        edtPotencia = findViewById(R.id.edtPotencia);
        edtHora = findViewById(R.id.edtHora);
        edtPreco = findViewById(R.id.edtPreco);
        txtRes = findViewById(R.id.txtRes);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
                dialogo.setTitle("ALERTA");
                dialogo.setMessage("Campo do nome não pode ser vazio");
                dialogo.setNeutralButton("Ok", null);
                if (edtNome.getText().toString().isEmpty()) {
                    dialogo.show();
                    return;
                } else if (edtPotencia.getText().toString().isEmpty()) {
                    dialogo.setMessage("Campo da potência não pode ser vazio");
                    dialogo.show();
                    return;
                } else if (edtHora.getText().toString().trim().isEmpty()) {
                    dialogo.setMessage("Campo da hora não pode ser vazio");
                    dialogo.show();
                    return;
                } else if (edtPreco.getText().toString().trim().isEmpty() ||
                        Double.parseDouble(edtPreco.getText().toString()) <= 0) {
                    dialogo.setMessage("Campo do preço não pode ser vazio ou menor e igual a zero");
                    dialogo.show();
                    return;
                }

                    int potencia;
                    double hora, ce, custo, preco;
                    String resultado;

                    potencia = Integer.parseInt(edtPotencia.getText().toString());
                    hora = Integer.parseInt(edtHora.getText().toString());
                    preco = Integer.parseInt(edtPreco.getText().toString());

                    ce = (potencia*hora)/1000;

                    custo = ce*preco;

                    resultado = "Resultados: \n"+
                            "Nome: "+edtNome.getText()+
                            "\nConsumo diário: "+ce+
                            "\nCusto estimado: "+custo;
                    txtRes.setText(resultado);
            }
        });
    }
}