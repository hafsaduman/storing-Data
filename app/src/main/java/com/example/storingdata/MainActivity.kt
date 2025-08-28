package com.example.storingdata

import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.storingdata.databinding.ActivityMainBinding




class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPref : SharedPreferences
    var AgeFromPref : Int? =null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        // shared preferences anahtar kılıt mantıgıyla çalışan kucuk bir data base
        // halihazırda yazılmış veriyi almak için get , PUT ile de anahtar verip dğerimzi kaydediyoruz
        }
        sharedPref = this.getSharedPreferences("com.example.storingdata", MODE_PRIVATE)
        AgeFromPref= sharedPref.getInt("Age",-1) // kaydedilmiş veri yoksa -1 döndür
        if (AgeFromPref != -1){
            binding.editText.setText ("Your Age : $UserAgePref ")
        }else
            binding.editText.setText ("Your Age :")
    }
    fun save (view: View) {
        val MyAge = binding.AgeText.text.toString().toIntOrNull()
        if ( MyAge != null){
            binding.editText.setText ("your Age : $MyAge ")
            sharedPref.edit().putInt("Age",MyAge).apply()
        }
    }
    fun delele (view : View){
     sharedPref.edit().remove("Age").apply()
    }
}