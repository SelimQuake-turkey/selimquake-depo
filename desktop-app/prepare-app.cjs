const fs = require('node:fs');
const path = require('node:path');

const source = path.resolve(__dirname, '..', 'turkey-edition');
const destination = path.join(__dirname, 'app');

if (!fs.existsSync(path.join(source, 'index.html'))) {
  throw new Error('turkey-edition/index.html bulunamadı.');
}

fs.rmSync(destination, { recursive: true, force: true });
fs.cpSync(source, destination, { recursive: true });
console.log('SELİMQUAKE TÜRKİYE dosyaları masaüstü uygulaması için hazırlandı.');
