# Nuvio TV – ExoPlayer kalite testi

Temel sürüm: resmi Nuvio TV 1.2.0-beta.11.

## Kurulum
- GitHub Actions içindeki PR Full Debug Build iş akışını exo-quality-test dalında çalıştırın.
- NuvioTV-ExoQuality-ARMv7 artefaktından APK'yı çıkarın.
- Test APK ayrı paket kimliğiyle kurulur; resmi Nuvio TV'yi silmeyin.

## Oynatma testi
1. ExoPlayer ile birden fazla çözünürlüğü olan izinli HLS veya DASH yayını açın.
2. Kumandayla oynatıcı kontrollerini ve diğer işlemler menüsünü açın.
3. Video kalitesi simgesinden 1080p veya 1440p seçin.
4. Yayın bilgileri ekranındaki gerçek video boyutunu kontrol edin.
5. Gerekirse deneysel 2K kodek uyumluluğunu etkinleştirip tekrar deneyin.
6. Takılma veya siyah ekran oluşursa deneysel modu kapatıp Otomatik seçin.

Kalite seçimi mevcut desteklenen video varyantları arasından yapılır; tek çözünürlük sunan yayına yeni çözünürlük eklemez.
Test sürümünde resmi uygulamanın özel sunucu anahtarları bulunmayabilir. Ayarlar ve giriş bilgileri ayrı tutulur.
