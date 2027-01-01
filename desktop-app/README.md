# SELİMQUAKE TÜRKİYE — Windows masaüstü uygulaması

Bu klasör, Türkiye sürümünü Chrome/Edge sekmesi açmadan kendi penceresinde çalıştıran Electron masaüstü kabuğunu içerir.

## Windows kurulum paketi

GitHub Actions, `desktop-app/` veya `turkey-edition/` içeriği değiştiğinde Windows x64 kurulum dosyasını oluşturur. İşlem tamamlanınca GitHub deposundaki **Actions** bölümünden son başarılı çalışmayı açıp **Windows installer** adlı artifact'i indirebilirsin.

## Geliştirici komutları

Node.js kurulu bir Windows bilgisayarda:

```powershell
cd desktop-app
npm install
npm start
```

Kurulum paketi oluşturmak için:

```powershell
npm run dist:win
```

Uygulama harita ve deprem verileri için internet bağlantısı kullanır. Harita/veri servisleri çalışmıyorsa bazı bölümler yüklenmeyebilir.

**Güvenlik:** Windows veya antivirüs bir dosyayı şüpheli bulursa korumayı kapatma ya da uyarıyı aşma. Dosyayı bir ebeveyn/yetişkinle birlikte kontrol et. Bu proje henüz imzalı bir Windows yayıncısına sahip değildir; bu nedenle Windows uyarı gösterebilir.
