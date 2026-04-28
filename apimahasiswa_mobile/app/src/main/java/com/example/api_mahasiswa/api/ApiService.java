package com.example.api_mahasiswa.api;

import com.example.api_mahasiswa.model.Mahasiswa;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {

    @GET("api/mahasiswa")
    Call<List<Mahasiswa>> getMahasiswa();

    @POST("api/mahasiswa")
    Call<Mahasiswa> createMahasiswa(@Body Mahasiswa mahasiswa);

    @PUT("api/mahasiswa/{id}")
    Call<Mahasiswa> updateMahasiswa(@Path("id") String id, @Body Mahasiswa mahasiswa);

    @DELETE("api/mahasiswa/{id}")
    Call<Void> deleteMahasiswa(@Path("id") String id);
}