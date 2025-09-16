package com.example.listado_alumnos

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerPersonas)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Lista mutable de alumnos
        val data = ArrayList<Alumno>()
        for (i in 1 until 50) {
            data.add(
                Alumno(
                    "Jocelyn",
                    "20207875",
                    "jmancilla18",
                    "https://www.freepik.es/fotos-vectores-gratis/cara-gato-pngh"
                )
            )
        }

        val adapter = AlumnoAdapter(this, data)
        recyclerView.adapter = adapter

        // Botón para agregar alumnos
        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        btnAgregar.setOnClickListener {
            val nuevoAlumno = Alumno(
                "Alumno Nuevo",
                "12345678",
                "nuevo@correo.com",
                "https://via.placeholder.com/150"
            )
            adapter.agregarAlumno(nuevoAlumno)
            recyclerView.scrollToPosition(adapter.itemCount - 1) // Desplazarse al último
        }

        // Ajustar padding por barras de sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
