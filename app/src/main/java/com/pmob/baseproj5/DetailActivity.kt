package com.pmob.baseproj5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.pmob.baseproj5.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var appExecutors: AppExecutor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        appExecutors = AppExecutor()

        val barangId = intent.getIntExtra("barang_id", -1)
        if (barangId != -1) {
            appExecutors.diskIO.execute {
                val dao = DatabaseBarang.getDatabase(this@DetailActivity).barangDao()
                val selectedBarang = dao.getBarangById(barangId)

                // Kembalikan ke UI thread untuk menampilkan data
                runOnUiThread {
                    binding.apply {
                        etNama.setText(selectedBarang.nama)
                        etJenis.setText(selectedBarang.jenis)
                        etharga.setText(selectedBarang.harga.toString())
                    }
                }

                // Tombol update
                binding.btnUpdate.setOnClickListener {
                    val updatedBarang = selectedBarang.copy(
                        nama = binding.etNama.text.toString(),
                        jenis = binding.etJenis.text.toString(),
                        harga = binding.etharga.text.toString().toIntOrNull() ?: 0
                    )

                    appExecutors.diskIO.execute {
                        dao.update(updatedBarang)
                        runOnUiThread {
                            finish() // Kembali ke halaman utama setelah update
                        }
                    }
                }

                // Tombol delete
                binding.btnDelete.setOnClickListener {
                    appExecutors.diskIO.execute {
                        dao.delete(selectedBarang)
                        runOnUiThread {
                            finish() // Kembali ke halaman utama setelah delete
                        }
                    }
                }
            }
        }
    }
}
