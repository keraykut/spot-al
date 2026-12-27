IF DB_ID(N'SpotALDB') IS NULL
    CREATE DATABASE SpotALDB;
GO

USE SpotALDB;
GO

IF OBJECT_ID(N'dbo.Kullanicilar', N'U') IS NULL
CREATE TABLE dbo.Kullanicilar (
    KullaniciID      INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    KullaniciAdi     NVARCHAR(50)  NOT NULL UNIQUE,
    KullaniciIsim    NVARCHAR(50)  NOT NULL,
    KullaniciSoyIsim NVARCHAR(50)  NOT NULL,
    Sifre            NVARCHAR(100) NOT NULL,
    Mail             NVARCHAR(100) NULL,
    TelNumara        NVARCHAR(20)  NULL
);
GO

IF OBJECT_ID(N'dbo.Ilan', N'U') IS NULL
CREATE TABLE dbo.Ilan (
    IlanID      INT IDENTITY(1,1) NOT NULL PRIMARY KEY,
    KullaniciID INT          NOT NULL,
    IlanTarihi  DATE         NOT NULL,
    IlanTuru    NVARCHAR(20) NOT NULL,
    CONSTRAINT FK_Ilan_Kullanici FOREIGN KEY (KullaniciID) REFERENCES dbo.Kullanicilar (KullaniciID)
);
GO

IF OBJECT_ID(N'dbo.Tasit', N'U') IS NULL
CREATE TABLE dbo.Tasit (
    IlanID          INT           NOT NULL PRIMARY KEY,
    TasitTuru       NVARCHAR(20)  NOT NULL,
    TasitFiyati     DECIMAL(18,2) NOT NULL,
    TasitAciklamasi NVARCHAR(500) NULL,
    TasitMarka      NVARCHAR(50)  NULL,
    TasitModel      NVARCHAR(50)  NOT NULL DEFAULT N'',
    TasitVites      NVARCHAR(20)  NULL,
    TasitFoto       NVARCHAR(500) NULL,
    TasitKilometre  INT           NULL,
    TasitYakit      NVARCHAR(20)  NULL,
    TasitModelYili  INT           NULL,
    CONSTRAINT FK_Tasit_Ilan FOREIGN KEY (IlanID) REFERENCES dbo.Ilan (IlanID) ON DELETE CASCADE
);
GO

IF OBJECT_ID(N'dbo.Konut', N'U') IS NULL
CREATE TABLE dbo.Konut (
    IlanID          INT           NOT NULL PRIMARY KEY,
    KonutTuru       NVARCHAR(20)  NOT NULL,
    KonutInsaatYili INT           NULL,
    KonutOdaSayisi  INT           NULL,
    KonutSatisKira  NVARCHAR(20)  NULL,
    KonutSehir      NVARCHAR(50)  NULL,
    KonutIlce       NVARCHAR(50)  NULL,
    KonutMahalle    NVARCHAR(100) NULL,
    KonutSokak      NVARCHAR(100) NULL,
    KonutFiyat      DECIMAL(18,2) NOT NULL,
    KonutAciklama   NVARCHAR(500) NULL,
    KonutFoto       NVARCHAR(500) NULL,
    CONSTRAINT FK_Konut_Ilan FOREIGN KEY (IlanID) REFERENCES dbo.Ilan (IlanID) ON DELETE CASCADE
);
GO

IF OBJECT_ID(N'dbo.Elektronik', N'U') IS NULL
CREATE TABLE dbo.Elektronik (
    IlanID             INT           NOT NULL PRIMARY KEY,
    ElektronikTuru     NVARCHAR(20)  NOT NULL,
    ElektronikMarka    NVARCHAR(50)  NULL,
    ElektronikFiyat    DECIMAL(18,2) NOT NULL,
    ElektronikAciklama NVARCHAR(500) NULL,
    ElektronikFoto     NVARCHAR(500) NULL,
    ElektronikModel    NVARCHAR(50)  NULL,
    CONSTRAINT FK_Elektronik_Ilan FOREIGN KEY (IlanID) REFERENCES dbo.Ilan (IlanID) ON DELETE CASCADE
);
GO

IF OBJECT_ID(N'dbo.Giyim', N'U') IS NULL
CREATE TABLE dbo.Giyim (
    IlanID        INT           NOT NULL PRIMARY KEY,
    GiyimTuru     NVARCHAR(20)  NOT NULL,
    GiyimBeden    NVARCHAR(20)  NULL,
    GiyimFiyat    DECIMAL(18,2) NOT NULL,
    GiyimAciklama NVARCHAR(500) NULL,
    GiyimFoto     NVARCHAR(500) NULL,
    GiyimMarka    NVARCHAR(50)  NULL,
    GiyimCinsiyet NVARCHAR(20)  NULL,
    CONSTRAINT FK_Giyim_Ilan FOREIGN KEY (IlanID) REFERENCES dbo.Ilan (IlanID) ON DELETE CASCADE
);
GO

IF OBJECT_ID(N'dbo.OzelDers', N'U') IS NULL
CREATE TABLE dbo.OzelDers (
    IlanID           INT           NOT NULL PRIMARY KEY,
    OzelDersDers     NVARCHAR(30)  NOT NULL,
    OzelDersSinif    NVARCHAR(30)  NOT NULL,
    OzelDersFiyat    DECIMAL(18,2) NOT NULL,
    OzelDersAciklama NVARCHAR(500) NULL,
    CONSTRAINT FK_OzelDers_Ilan FOREIGN KEY (IlanID) REFERENCES dbo.Ilan (IlanID) ON DELETE CASCADE
);
GO

IF OBJECT_ID(N'dbo.Favoriler', N'U') IS NULL
CREATE TABLE dbo.Favoriler (
    IlanID      INT NOT NULL,
    KullaniciID INT NOT NULL,
    CONSTRAINT PK_Favoriler PRIMARY KEY (IlanID, KullaniciID),
    CONSTRAINT FK_Favoriler_Ilan FOREIGN KEY (IlanID) REFERENCES dbo.Ilan (IlanID) ON DELETE CASCADE,
    CONSTRAINT FK_Favoriler_Kullanici FOREIGN KEY (KullaniciID) REFERENCES dbo.Kullanicilar (KullaniciID)
);
GO
