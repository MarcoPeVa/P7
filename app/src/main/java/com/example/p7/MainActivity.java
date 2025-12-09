package com.example.p7;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    Button btnF1, btnF2;
    Fragment fragmentHistoria, fragmentSpecs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnF1 = findViewById(R.id.btnF1);
        btnF2 = findViewById(R.id.btnF2);

        fragmentHistoria = new PrimerFragment();
        fragmentSpecs = new SegundoFragment();

        // Cargar el primer fragmento al iniciar la app
        getSupportFragmentManager().beginTransaction()
                .add(R.id.contenedorFragment, fragmentHistoria)
                .commit();

        btnF1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cambiarFragmento(fragmentHistoria);
                // Cambiar colores para efecto visual
                btnF1.setBackgroundColor(getColor(R.color.blue_main));
                btnF2.setBackgroundColor(getColor(R.color.text_secondary));
            }
        });

        btnF2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cambiarFragmento(fragmentSpecs);
                // Cambiar colores para efecto visual
                btnF1.setBackgroundColor(getColor(R.color.text_secondary));
                btnF2.setBackgroundColor(getColor(R.color.blue_main));
            }
        });
    }

    private void cambiarFragmento(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.contenedorFragment, fragment);
        transaction.commit();
    }
}