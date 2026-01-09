package id.ac.polbeng.latihanapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.Button
import android.widget.TextView



class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val nameEditText : EditText = findViewById(R.id.nameEditText)
        val sayHelloButton : Button = findViewById(R.id.sayHelloButton)
        val sayHelloTextView : TextView = findViewById(R.id.sayHelloTextView)

        sayHelloButton.setOnClickListener {
            val name = nameEditText.text.toString().trim()
            sayHelloTextView.text = "Hello $name"
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}