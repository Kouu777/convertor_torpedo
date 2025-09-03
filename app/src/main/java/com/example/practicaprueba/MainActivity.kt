package com.example.practicaprueba

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Mapear id's
        val btnSesion:Button = findViewById(R.id.btn_sesion)
        val etxUsuario:EditText = findViewById(R.id.etx_usuario)
        val etxpCont:EditText = findViewById(R.id.etxp_contr)
        val txMsj:TextView = findViewById(R.id.tx_mensaje)

        //var asignar usuario
        var usuarioPred = "mart.vidals@duocuc.cl"
        var passwdPred = "admin1234"

        btnSesion.setOnClickListener(){
            if(etxUsuario.text.toString() == usuarioPred
                && etxpCont.text.toString() == passwdPred){

                //Crear obj intent
                val nuevaVent = Intent(this, Activity2Conv::class.java)

                //Variable para llamar al metodo putExtra
                var sessUser = etxUsuario.text.toString()

                nuevaVent.putExtra("Sesión",sessUser)
                nuevaVent.putExtra("contr",etxpCont.text.toString())
                startActivity(nuevaVent)

                val toast = Toast.makeText(this, "Binenido: " +sessUser, Toast.LENGTH_SHORT)
                toast.show()
                txMsj.text = "Login OK"
            }else{
                txMsj.text = "Login NO"
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}