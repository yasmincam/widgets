package com.example.widgets;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerViews extends AppCompatActivity {

    ArrayList<String> listaAlumnos = new ArrayList<>();
    RecyclerView recyclerAlumnos;

    private void loadUI(){
        recyclerAlumnos = findViewById(R.id.recycleAlumnos);
    }

    private void alumnosLista(){
        listaAlumnos.add("Juan");
        listaAlumnos.add("Juana");
        listaAlumnos.add("Maria");
        listaAlumnos.add("Lucero");
        listaAlumnos.add("Ines");
        listaAlumnos.add("Jorge");
        listaAlumnos.add("Brian");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recycler_views);


        loadUI();
        alumnosLista();

        recyclerAlumnos.setLayoutManager(new LinearLayoutManager(this));
        AdapterDatos adaptador = new AdapterDatos(listaAlumnos);
        recyclerAlumnos.setAdapter(adaptador);
    }
}