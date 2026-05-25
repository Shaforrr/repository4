package id.ac.polbeng.akshaandestian.androidkotlinapp

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import id.ac.polbeng.akshaandestian.androidkotlinapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    companion object {
        const val REQUEST_CODE = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvCounter.text = "0"

        // Counter
        binding.btnAddNumber.setOnClickListener {
            val curr = binding.tvCounter.text.toString().toInt()
            binding.tvCounter.text = (curr + 1).toString()
        }

        binding.btnSubtractNumber.setOnClickListener {
            val curr = binding.tvCounter.text.toString().toInt()
            binding.tvCounter.text = (curr - 1).toString()
        }

        binding.btnResetNumber.setOnClickListener {
            binding.tvCounter.text = "0"
        }

        // Event
        binding.btnDisplayMessage.setOnClickListener {
            Toast.makeText(this, "Hello World", Toast.LENGTH_LONG).show()
        }

        binding.btnDisplayMessage.setOnLongClickListener {
            Snackbar.make(binding.rootLayout, "Long Click", Snackbar.LENGTH_LONG).show()
            true
        }

        // Intent pindah
        binding.btnNext.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }

        // Kirim nama
        binding.btnKirimNama.setOnClickListener {
            val nama = binding.etNama.text.toString()

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("nama", nama)

            startActivity(intent)
        }

        // BMI (KG & CM)
        binding.btnBMI.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val weightText = binding.inputWeight.text.toString()
            val heightText = binding.inputHeight.text.toString()

            if (nama.isEmpty() || weightText.isEmpty() || heightText.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val weight = weightText.toDouble() // kg
            val height = heightText.toDouble() // cm

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("nama", nama)
            intent.putExtra("weight", weight)
            intent.putExtra("height", height)

            startActivityForResult(intent, REQUEST_CODE)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            val bmi = data?.getDoubleExtra("bmi", 0.0)
            val nama = data?.getStringExtra("nama")
            val kategori = data?.getStringExtra("kategori")

            binding.tvCounter.text = "Halo, $nama\nBMI: %.2f\nKategori: $kategori".format(bmi)
        }
    }
}