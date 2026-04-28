const express = require('express');
const mongoose = require('mongoose');
const cors = require('cors');
require('dotenv').config();

const app = express();
app.use(cors());
app.use(express.json());

// 1. Koneksi ke MongoDB
mongoose.connect(process.env.MONGO_URI)
    .then(() => console.log("Terhubung ke MongoDB"))
    .catch(err => console.error("Gagal koneksi:", err));

// 2. Definisi Skema Barang
const mahasiswaSchema = new mongoose.Schema({
    nim: String,
    nama: String,
    jk: String,
    prodi: Object,
    hobi: mongoose.Schema.Types.Mixed, // bisa array atau string
    usia: Number
});

const Mahasiswa = mongoose.model('Mahasiswa', mahasiswaSchema, 'mahasiswa');

// 3. Endpoint CRUD
// GET: Ambil semua data
// GET semua mahasiswa
app.get('/api/mahasiswa', async (req, res) => {
    const data = await Mahasiswa.find();

    console.log("DATA DARI DB:", data); // 👈 tambahin ini

    res.json(data);
});

// POST tambah mahasiswa
app.post('/api/mahasiswa', async (req, res) => {
    const baru = new Mahasiswa(req.body);
    await baru.save();
    res.json({ message: "Data berhasil ditambah", data: baru });
});

// PUT update mahasiswa
app.put('/api/mahasiswa/:id', async (req, res) => {
    const update = await Mahasiswa.findByIdAndUpdate(
        req.params.id,
        req.body,
        { new: true }
    );
    res.json(update);
});

// DELETE mahasiswa
app.delete('/api/mahasiswa/:id', async (req, res) => {
    await Mahasiswa.findByIdAndDelete(req.params.id);
    res.json({ message: "Data berhasil dihapus" });
});

// Jalankan Server
const PORT = process.env.PORT || 5000;
app.listen(PORT, '0.0.0.0', () => {
    console.log(`Server jalan di port ${PORT}`);
})