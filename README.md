# SPOTAL

İkinci el ürün, konut, taşıt ve özel ders ilanlarının verildiği ve incelendiği JavaFX masaüstü uygulaması. Veriler Microsoft SQL Server'da tutulur.

## Özellikler

- Kayıt olma ve giriş yapma
- Beş kategoride ilan verme: taşıt, konut, elektronik, giyim, özel ders
- İlanları listeleme, kategoriye göre süzme ve ayrıntısını görme
- İlanları favorilere ekleme ve çıkarma

## Kullanılan teknolojiler

Java 17, JavaFX 21, Maven, Microsoft SQL Server (JDBC)

## Kurulum

1. `sql/01_tablolar.sql` dosyasını SQL Server Management Studio'da çalıştırın. `SpotALDB` veri tabanını ve tabloları oluşturur.
2. SQL Server'da bu veri tabanına erişebilen bir kullanıcı tanımlayın.
3. Bağlantı bilgilerini ortam değişkeni olarak verin: `SPOTAL_DB_KULLANICI` ve `SPOTAL_DB_SIFRE`. IntelliJ'de **Run › Edit Configurations › Environment variables** alanına yazılabilir.
4. Uygulamayı başlatın:

```
mvnw.cmd clean javafx:run
```

macOS ve Linux'ta `./mvnw clean javafx:run` kullanın.

## Bilinen eksikler

- Kullanıcı şifreleri özetlenmeden saklanıyor; bcrypt gibi bir yöntem eklenmeli.
- Konut ilanında oda sayısı tam sayı girilmelidir, "3+1" biçimi kabul edilmez.
