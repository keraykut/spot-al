package org.example.demo3;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VeriTabaniYoneticisi {

    private static VeriTabaniYoneticisi instance;

    // Singleton Yapısı
    public static VeriTabaniYoneticisi getInstance() {
        if (instance == null) instance = new VeriTabaniYoneticisi();
        return instance;
    }


    //  1. KULLANICI & TEMEL İŞLEMLER


    public boolean kullaniciKayit(String kadi, String isim, String soyisim, String sifre, String mail, String tel) {
        String sql = "INSERT INTO Kullanicilar (KullaniciAdi, KullaniciIsim, KullaniciSoyIsim, Sifre, Mail, TelNumara) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, kadi);
            pstmt.setString(2, isim);
            pstmt.setString(3, soyisim);
            pstmt.setString(4, sifre);
            pstmt.setString(5, mail);
            pstmt.setString(6, tel);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    //Kullanıcının giriş işlemlerini yönetir
    public int girisYap(String kadi, String sifre) {
        String sql = "SELECT KullaniciID FROM Kullanicilar WHERE KullaniciAdi = ? AND Sifre = ?";
        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, kadi);
            pstmt.setString(2, sifre);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt("KullaniciID");
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }
    //Ilan tablosuna ilan kaydeder
    private int anaIlanKaydet(int kullaniciId, String ilanTuru) {
        String sql = "INSERT INTO Ilan (KullaniciID, IlanTarihi, IlanTuru) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, kullaniciId);
            pstmt.setDate(2, Date.valueOf(LocalDate.now()));
            pstmt.setString(3, ilanTuru);
            if (pstmt.executeUpdate() > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }

    // ==========================================
    // --- 2. VERİ ÇEKME (LİSTELEME) İŞLEMLERİ ---
    // ==========================================

    // --- TÜM İLANLARI GETİR (Ana Sayfa İçin) ---
    public List<Ilan> tumIlanlariGetir() {
        List<Ilan> ilanListesi = new ArrayList<>();
        String sql =
                "SELECT T.IlanID, T.TasitAciklamasi as Baslik, T.TasitFiyati as Fiyat, T.TasitFoto as Foto, 'Tasit' as Kategori, I.KullaniciID " +
                        "FROM Tasit T JOIN Ilan I ON T.IlanID = I.IlanID " +
                        "UNION ALL " +
                        "SELECT K.IlanID, K.KonutAciklama, K.KonutFiyat, K.KonutFoto, 'Konut', I.KullaniciID " +
                        "FROM Konut K JOIN Ilan I ON K.IlanID = I.IlanID " +
                        "UNION ALL " +
                        "SELECT E.IlanID, E.ElektronikAciklama, E.ElektronikFiyat, E.ElektronikFoto, 'Elektronik', I.KullaniciID " +
                        "FROM Elektronik E JOIN Ilan I ON E.IlanID = I.IlanID " +
                        "UNION ALL " +
                        "SELECT G.IlanID, G.GiyimAciklama, G.GiyimFiyat, G.GiyimFoto, 'Giyim', I.KullaniciID " +
                        "FROM Giyim G JOIN Ilan I ON G.IlanID = I.IlanID " +
                        "UNION ALL " +
                        "SELECT O.IlanID, O.OzelDersAciklama, O.OzelDersFiyat, NULL, 'OzelDers', I.KullaniciID " +
                        "FROM OzelDers O JOIN Ilan I ON O.IlanID = I.IlanID";

        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while(rs.next()) {
                Ilan ilan = new Ilan();
                ilan.setId(rs.getInt("IlanID"));
                ilan.setBaslik(rs.getString("Baslik"));
                ilan.setFiyat(rs.getDouble("Fiyat"));
                ilan.setResimYolu(rs.getString("Foto"));
                ilan.setKategori(rs.getString("Kategori"));
                ilan.setKullaniciId(rs.getInt("KullaniciID"));
                ilanListesi.add(ilan);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return ilanListesi;
    }

    // --- KATEGORİYE GÖRE FİLTRELEME (Butonlar İçin Gerekli Olan Metot) ---
    public List<Ilan> kategoriyeGoreGetir(String tabloAdi, String turSutunu, String arananDeger) {
        List<Ilan> ilanListesi = new ArrayList<>();
        String sql = "SELECT * FROM " + tabloAdi + " T JOIN Ilan I ON T.IlanID = I.IlanID";

        // Eğer alt kategori seçilmişse WHERE ekle ve TRIM ile nchar boşluklarını sil
        if (turSutunu != null && arananDeger != null) {
            sql += " WHERE TRIM(T." + turSutunu + ") = ?";
        }

        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (turSutunu != null && arananDeger != null) {
                pstmt.setString(1, arananDeger);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                while(rs.next()) {
                    Ilan ilan = new Ilan();
                    ilan.setId(rs.getInt("IlanID"));
                    ilan.setKullaniciId(rs.getInt("KullaniciID"));
                    ilan.setKategori(tabloAdi);

                    // Sütun isimlerini paylaştığın resimlerdeki isimlerle BİREBİR eşledim
                    if (tabloAdi.equals("Tasit")) {
                        ilan.setBaslik(rs.getString("TasitAciklamasi"));
                        ilan.setFiyat(rs.getDouble("TasitFiyati"));
                        ilan.setResimYolu(rs.getString("TasitFoto"));
                    } else if (tabloAdi.equals("Konut")) {
                        ilan.setBaslik(rs.getString("KonutAciklama"));
                        ilan.setFiyat(rs.getDouble("KonutFiyat"));
                        ilan.setResimYolu(rs.getString("KonutFoto"));
                    } else if (tabloAdi.equals("Elektronik")) {
                        ilan.setBaslik(rs.getString("ElektronikAciklama"));
                        ilan.setFiyat(rs.getDouble("ElektronikFiyat"));
                        ilan.setResimYolu(rs.getString("ElektronikFoto"));
                    } else if (tabloAdi.equals("Giyim")) {
                        ilan.setBaslik(rs.getString("GiyimAciklama"));
                        ilan.setFiyat(rs.getDouble("GiyimFiyat"));
                        ilan.setResimYolu(rs.getString("GiyimFoto"));
                    } else if (tabloAdi.equals("OzelDers")) {
                        ilan.setBaslik(rs.getString("OzelDersAciklama"));
                        ilan.setFiyat(rs.getDouble("OzelDersFiyat"));
                    }
                    ilanListesi.add(ilan);
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return ilanListesi;
    }

    // ==========================================
    // --- 3. İLAN EKLEME METOTLARI ---
    // ==========================================

    public void tasitEkle(Tasit tasit) {
        int ilanId = anaIlanKaydet(tasit.getKullaniciId(), "Tasit");
        if (ilanId == -1) return;

        // Sorguya TasitModel sütununu ekledik
        String sql = "INSERT INTO Tasit (IlanID, TasitTuru, TasitFiyati, TasitAciklamasi, TasitMarka, TasitModel, TasitVites, TasitFoto, TasitKilometre, TasitYakit, TasitModelYili) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getBaglanti(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, ilanId);
            pstmt.setString(2, tasit.getTasitturu().name());
            pstmt.setDouble(3, tasit.getFiyat());
            pstmt.setString(4, tasit.getAciklama());
            pstmt.setString(5, tasit.getMarka());
            pstmt.setString(6, tasit.getTasitModel()); // MODEL BURAYA GELMELİ
            pstmt.setString(7, tasit.getVitesTuru());
            pstmt.setString(8, tasit.getResimYolu());
            pstmt.setInt(9, tasit.getKilometre());
            pstmt.setString(10, tasit.getYakitTipi());
            pstmt.setInt(11, tasit.getModelYili());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void konutEkle(Konut konut) {
        int ilanId = anaIlanKaydet(konut.getKullaniciId(), "Konut");
        if (ilanId == -1) return;
        String sql = "INSERT INTO Konut (IlanID, KonutTuru, KonutInsaatYili, KonutOdaSayisi, KonutSatisKira, KonutSehir, KonutIlce, KonutMahalle, KonutSokak, KonutFiyat, KonutAciklama, KonutFoto) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getBaglanti(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, ilanId);
            pstmt.setString(2, konut.getKonuttipi().name());
            pstmt.setInt(3, konut.getYapimYili());
            pstmt.setString(4, konut.getOdaSayisi());
            pstmt.setString(5, konut.getSatisTuru());
            pstmt.setString(6, konut.getSehir());
            pstmt.setString(7, konut.getIlce());
            pstmt.setString(8, konut.getMahalle());
            pstmt.setString(9, konut.getSokak());
            pstmt.setDouble(10, konut.getFiyat());
            pstmt.setString(11, konut.getAciklama());
            pstmt.setString(12, konut.getResimYolu());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void teknolojiEkle(Teknoloji tekno) {
        int ilanId = anaIlanKaydet(tekno.getKullaniciId(), "Teknoloji");
        if (ilanId == -1) return;
        // ElektronikModel sütunu eklendi ve sıralama görsele göre güncellendi
        String sql = "INSERT INTO Elektronik (IlanID, ElektronikTuru, ElektronikMarka, ElektronikFiyat, ElektronikAciklama, ElektronikFoto, ElektronikModel) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getBaglanti(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, ilanId);
            pstmt.setString(2, tekno.getTeknolojituru().name());
            pstmt.setString(3, tekno.getMarka());
            pstmt.setDouble(4, tekno.getFiyat());
            pstmt.setString(5, tekno.getAciklama());
            pstmt.setString(6, tekno.getResimYolu());
            pstmt.setString(7, tekno.getModel());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void giyimEkle(Giyim giyim) {
        int ilanId = anaIlanKaydet(giyim.getKullaniciId(), "Giyim");
        if (ilanId == -1) return;
        String sql = "INSERT INTO Giyim (IlanID, GiyimTuru, GiyimBeden, GiyimFiyat, GiyimAciklama, GiyimFoto, GiyimMarka, GiyimCinsiyet) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getBaglanti(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, ilanId);
            pstmt.setString(2, giyim.getGiyimturu().name());
            pstmt.setString(3, giyim.getBeden());
            pstmt.setDouble(4, giyim.getFiyat());
            pstmt.setString(5, giyim.getAciklama());
            pstmt.setString(6, giyim.getResimYolu());
            pstmt.setString(7, giyim.getMarka());
            pstmt.setString(8, giyim.getCinsiyet());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void ozelDersEkle(OzelDers ders) {
        int ilanId = anaIlanKaydet(ders.getKullaniciId(), "OzelDers");
        if (ilanId == -1) return;
        String sql = "INSERT INTO OzelDers (IlanID, OzelDersDers, OzelDersSinif, OzelDersFiyat, OzelDersAciklama) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getBaglanti(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, ilanId);
            pstmt.setString(2, ders.getDersTuru().name());
            pstmt.setString(3, ders.getEgitimSeviyesi().name());
            pstmt.setDouble(4, ders.getFiyat());
            pstmt.setString(5, ders.getAciklama());
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // ==========================================
    // --- 4. FAVORİ İŞLEMLERİ (GÜNCEL) ---
    // ==========================================
    // ==========================================
// --- 4. FAVORİ İŞLEMLERİ (GÜNCEL) ---
// ==========================================

    // ⭐ FAVORİ TOGGLE (EKLE / SİL)
    public boolean favoriToggle(int ilanId, int kullaniciId) {
        if (kullaniciId <= 0) {
            System.out.println("❌ Kullanıcı giriş yapmamış.");
            return false;
        }

        String kontrolSql = "SELECT COUNT(*) FROM Favoriler WHERE IlanID = ? AND KullaniciID = ?";
        String ekleSql = "INSERT INTO Favoriler (IlanID, KullaniciID) VALUES (?, ?)";
        String silSql  = "DELETE FROM Favoriler WHERE IlanID = ? AND KullaniciID = ?";

        try (Connection conn = DBConnection.getBaglanti()) {

            try (PreparedStatement kontrol = conn.prepareStatement(kontrolSql)) {
                kontrol.setInt(1, ilanId);
                kontrol.setInt(2, kullaniciId);
                ResultSet rs = kontrol.executeQuery();

                if (rs.next() && rs.getInt(1) > 0) {
                    // ❤️ FAVORİ VAR → SİL
                    try (PreparedStatement sil = conn.prepareStatement(silSql)) {
                        sil.setInt(1, ilanId);
                        sil.setInt(2, kullaniciId);
                        sil.executeUpdate();
                        return false; // artık favori değil
                    }
                } else {
                    // 🤍 FAVORİ YOK → EKLE
                    try (PreparedStatement ekle = conn.prepareStatement(ekleSql)) {
                        ekle.setInt(1, ilanId);
                        ekle.setInt(2, kullaniciId);
                        ekle.executeUpdate();
                        return true; // artık favori
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    public boolean favoriyeEkle(int ilanId, int kullaniciId) {
        if (kullaniciId <= 0) return false;

        // Sadece 2 parametreli INSERT kullanıyoruz
        String sql = "INSERT INTO Favoriler (IlanID, KullaniciID) VALUES (?, ?)";

        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, ilanId);
            pstmt.setInt(2, kullaniciId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Favori silme metodu
    public boolean favoriSil(int ilanId, int kullaniciId) {
        if (kullaniciId <= 0 || ilanId <= 0) {
            System.out.println("❌ Favori silinemedi: Geçersiz ID veya Kullanıcı!");
            return false;
        }

        String sql = "DELETE FROM Favoriler WHERE IlanID = ? AND KullaniciID = ?";

        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, ilanId);
            pstmt.setInt(2, kullaniciId);

            int etkilenenSatir = pstmt.executeUpdate();

            if (etkilenenSatir > 0) {
                System.out.println("✅ Favori silindi → IlanID: " + ilanId);
                return true;
            } else {
                System.out.println("⚠️ Silinecek favori kaydı bulunamadı.");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("🔥 Favori silme sırasında SQL hatası!");
            e.printStackTrace();
            return false;
        }
    }

    public List<Ilan> favoriIlanlariGetir(int kullaniciId) {
        List<Ilan> favoriler = new ArrayList<>();
        // favoriIlanlariGetir metodundaki sorgu satırı
        String sql = "SELECT I.IlanID, I.IlanTuru FROM Ilan I " +
                "JOIN Favoriler F ON I.IlanID = F.IlanID " + // 'Favoriler' mi 'FavoriIlanlar' mı?
                "WHERE F.KullaniciID = ?";

        // Güvenlik: Kullanıcı ID geçersizse boş liste dön
        if (kullaniciId <= 0) return favoriler;



        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, kullaniciId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int ilanId = rs.getInt("IlanID");
                String tur = rs.getString("IlanTuru");

                // KRİTİK DÜZELTME: Kategori bilgisini kontrol et
                if (tur != null && !tur.trim().isEmpty()) {
                    Ilan detay = ilanDetayGetir(ilanId, tur.trim());
                    if (detay != null) {
                        detay.setFavoriMi(true);
                        favoriler.add(detay);
                    }
                } else {
                    System.err.println("Hata: IlanID " + ilanId + " için IlanTuru veritabanında boş!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return favoriler;
    }
    public Ilan ilanDetayGetir(int ilanId, String kategori) {
        Ilan ilan = null;
        if (kategori.equalsIgnoreCase("Teknoloji")) {
            kategori = "Elektronik";
        }
        // Sorguda 'I' ana tabloyu, 'T' ise detay tablosunu temsil eder.
        // Başlık ve Fiyat artık 'T' (detay) tablosundan çekiliyor.
        String sql = "SELECT I.KullaniciID, T.* FROM Ilan I JOIN " + kategori + " T ON I.IlanID = T.IlanID WHERE I.IlanID = ?";

        try (Connection conn = DBConnection.getBaglanti();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, ilanId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                if (kategori.equalsIgnoreCase("Tasit")) {
                    ilan = new Tasit(
                            rs.getDouble("TasitFiyati"),      // Fiyat
                            rs.getString("TasitFoto"),        // Resim Yolu
                            "Tasit",                          // Kategori
                            rs.getString("TasitAciklamasi"),  // Açıklama
                            rs.getInt("KullaniciID"),         // Kullanıcı ID
                            Tasitturu.valueOf(rs.getString("TasitTuru").trim()), // Enum
                            rs.getString("TasitYakit"),       // Yakıt
                            rs.getInt("TasitKilometre"),      // KM
                            rs.getString("TasitMarka"),       // Marka
                            rs.getInt("TasitModelYili"),      // Yıl
                            rs.getString("TasitVites"),
                            // Vites
                            rs.getString("TasitModel").trim());

                } else if (kategori.equalsIgnoreCase("Konut")) {
                    ilan = new Konut(
                            rs.getDouble("KonutFiyat"),       // Fiyat
                            rs.getString("KonutFoto"),        // Resim
                            "Konut",                          // Kategori
                            rs.getString("KonutAciklama"),    // Açıklama
                            rs.getInt("KullaniciID"),
                            String.valueOf(rs.getInt("KonutOdaSayisi")), // Oda Sayısı
                            rs.getString("KonutSehir"),       // Şehir
                            rs.getString("KonutIlce"),        // İlçe
                            rs.getString("KonutMahalle"),     // Mahalle
                            rs.getString("KonutSokak"),       // Sokak
                            KonutturuEnum.valueOf(rs.getString("KonutTuru").trim()), // Enum
                            rs.getInt("KonutInsaatYili"),     // Yıl
                            rs.getString("KonutSatisKira")    // Satış Türü
                    );
                } else if (kategori.equalsIgnoreCase("Elektronik")) {
                    ilan = new Teknoloji(
                            rs.getDouble("ElektronikFiyat"),  // Fiyat
                            rs.getString("ElektronikFoto"),   // Resim
                            "Teknoloji",                      // Kategori
                            rs.getString("ElektronikAciklama"), // Açıklama
                            rs.getInt("KullaniciID"),
                            rs.getString("ElektronikMarka"),  // Marka
                            rs.getString("ElektronikModel"),  // Model
                            TeknolojituruEnum.valueOf(rs.getString("ElektronikTuru").trim()) // Enum
                    );
                } else if (kategori.equalsIgnoreCase("Giyim")) {
                    ilan = new Giyim(
                            rs.getDouble("GiyimFiyat"),       // Fiyat
                            rs.getString("GiyimFoto"),        // Resim
                            "Giyim",                          // Kategori
                            rs.getString("GiyimAciklama"),    // Açıklama
                            rs.getInt("KullaniciID"),
                            "Marka Bilgisi",                  // Marka (Tabloda yoksa sabit veya açıklama)
                            "Sıfır",                          // Aşınma Miktarı
                            rs.getString("GiyimBeden"),       // Beden
                            rs.getString("GiyimCinsiyet"),    // Cinsiyet
                            GiyimEnum.valueOf(rs.getString("GiyimTuru").trim()) // Enum
                    );
                } else if (kategori.equalsIgnoreCase("OzelDers")) {
                    ilan = new OzelDers(
                            rs.getDouble("OzelDersFiyat"),    // Fiyat
                            null,                             // Resim (OzelDers tablosunda resim yok)
                            rs.getString("OzelDersAciklama"), // Açıklama
                            "OzelDers",                       // Kategori
                            rs.getInt("KullaniciID"),
                            OzeldersEnum.valueOf(rs.getString("OzelDersDers").trim()), // Enum
                            OzeldersEnum.valueOf(rs.getString("OzelDersSinif").trim()) // Enum
                    );
                }

                if (ilan != null) ilan.setId(rs.getInt("IlanID"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ilan;
    }
}