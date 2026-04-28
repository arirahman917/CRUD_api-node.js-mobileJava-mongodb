package com.example.api_mahasiswa;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.api_mahasiswa.api.ApiClient;
import com.example.api_mahasiswa.api.ApiService;
import com.example.api_mahasiswa.model.Mahasiswa;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText etNim, etNama, etJk, etUsia;
    Button btnSimpan;
    RecyclerView rvMahasiswa;
    MahasiswaAdapter adapter;
    ApiService apiService;
    String currentId = null; // Untuk melacak apakah sedang Edit atau Create

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etJk = findViewById(R.id.etJk);
        etUsia = findViewById(R.id.etUsia);
        btnSimpan = findViewById(R.id.btnSimpan);
        rvMahasiswa = findViewById(R.id.rvMahasiswa);

        apiService = ApiClient.getRetrofit().create(ApiService.class);

        // Setup RecyclerView
        rvMahasiswa.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MahasiswaAdapter(new ArrayList<>(), new MahasiswaAdapter.OnActionClickListener() {
            @Override
            public void onEdit(Mahasiswa m) {
                // Isi form dengan data yang mau diedit
                currentId = m.getId();
                etNim.setText(m.getNim());
                etNama.setText(m.getNama());
                etJk.setText(m.getJk());
                etUsia.setText(String.valueOf(m.getUsia()));
                btnSimpan.setText("Update Data");
            }

            @Override
            public void onDelete(String id) {
                deleteMahasiswa(id);
            }
        });
        rvMahasiswa.setAdapter(adapter);

        fetchMahasiswa();

        btnSimpan.setOnClickListener(v -> {
            String nim = etNim.getText().toString();
            String nama = etNama.getText().toString();
            String jk = etJk.getText().toString();
            String usiaStr = etUsia.getText().toString();

            if (nim.isEmpty() || nama.isEmpty() || jk.isEmpty() || usiaStr.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show();
                return;
            }

            Mahasiswa m = new Mahasiswa(nim, nama, jk, Integer.parseInt(usiaStr));

            if (currentId == null) {
                saveMahasiswa(m);
            } else {
                updateMahasiswa(currentId, m);
            }
        });
    }

    private void fetchMahasiswa() {
        apiService.getMahasiswa().enqueue(new Callback<List<Mahasiswa>>() {
            @Override
            public void onResponse(Call<List<Mahasiswa>> call, Response<List<Mahasiswa>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setData(response.body());
                }
            }

            @Override
            public void onFailure(Call<List<Mahasiswa>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Gagal ambil data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveMahasiswa(Mahasiswa m) {
        apiService.createMahasiswa(m).enqueue(new Callback<Mahasiswa>() {
            @Override
            public void onResponse(Call<Mahasiswa> call, Response<Mahasiswa> response) {
                if (response.isSuccessful()) {
                    clearForm();
                    fetchMahasiswa();
                    Toast.makeText(MainActivity.this, "Berhasil simpan", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Mahasiswa> call, Throwable t) { /* handle error */ }
        });
    }

    private void updateMahasiswa(String id, Mahasiswa m) {
        apiService.updateMahasiswa(id, m).enqueue(new Callback<Mahasiswa>() {
            @Override
            public void onResponse(Call<Mahasiswa> call, Response<Mahasiswa> response) {
                if (response.isSuccessful()) {
                    clearForm();
                    fetchMahasiswa();
                    Toast.makeText(MainActivity.this, "Berhasil update", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Mahasiswa> call, Throwable t) { /* handle error */ }
        });
    }

    private void deleteMahasiswa(String id) {
        apiService.deleteMahasiswa(id).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    fetchMahasiswa();
                    Toast.makeText(MainActivity.this, "Berhasil hapus", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) { /* handle error */ }
        });
    }

    private void clearForm() {
        etNim.setText("");
        etNama.setText("");
        etJk.setText("");
        etUsia.setText("");
        currentId = null;
        btnSimpan.setText("Simpan Data");
    }
}