package id.ac.polbeng.akshaandestian.androidkotlinapp

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import id.ac.polbeng.akshaandestian.androidkotlinapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra("nama")
        val weight = intent.getDoubleExtra("weight", 0.0) // kg
        val height = intent.getDoubleExtra("height", 0.0) // cm

        binding.tvNama.text = "Halo, $nama"
        binding.tvData.text = "Berat: $weight kg | Tinggi: $height cm"

        binding.btnCalculate.setOnClickListener {

            // 🔥 KONVERSI CM → METER
            val heightMeter = height / 100

            val bmi = weight / (heightMeter * heightMeter)

            // kategori BMI
            val kategori = when {
                bmi < 18.5 -> "Kurus"
                bmi < 25 -> "Normal"
                bmi < 30 -> "Gemuk"
                else -> "Obesitas"
            }

            // tampil di halaman kedua
            binding.tvData.text = "Halo, $nama\nBMI: %.2f\nKategori: $kategori".format(bmi)

            val result = Intent()
            result.putExtra("bmi", bmi)
            result.putExtra("nama", nama)
            result.putExtra("kategori", kategori)

            setResult(Activity.RESULT_OK, result)
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}