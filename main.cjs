const { app, BrowserWindow, shell, session, dialog } = require('electron');
const path = require('node:path');

let locationPermission = false;
let locationPromptShown = false;

function createWindow() {
  const win = new BrowserWindow({
    width: 1440,
    height: 940,
    minWidth: 900,
    minHeight: 620,
    backgroundColor: '#07111e',
    autoHideMenuBar: true,
    webPreferences: {
      contextIsolation: true,
      nodeIntegration: false,
      sandbox: true
    }
  });

  win.loadFile(path.join(__dirname, 'index.html'));

  win.webContents.setWindowOpenHandler(({ url }) => {
    if (url.startsWith('https://')) shell.openExternal(url);
    return { action: 'deny' };
  });
}

app.whenReady().then(() => {
  session.defaultSession.setPermissionCheckHandler((_webContents, permission) => {
    return permission === 'geolocation' && locationPermission;
  });

  session.defaultSession.setPermissionRequestHandler((webContents, permission, callback) => {
    if (permission !== 'geolocation') {
      callback(false);
      return;
    }
    if (locationPermission) {
      callback(true);
      return;
    }
    if (locationPromptShown) {
      callback(false);
      return;
    }

    locationPromptShown = true;
    const win = BrowserWindow.fromWebContents(webContents);
    dialog.showMessageBox(win, {
      type: 'question',
      title: 'SELİM QUAKE · Konum izni',
      message: 'Haritada bulunduğun yeri göstermek için konum izni verilsin mi?',
      detail: 'Konumun yalnızca uygulama içinde mavi işaret olarak gösterilir.',
      buttons: ['İzin ver', 'Şimdi değil'],
      defaultId: 0,
      cancelId: 1,
      noLink: true
    }).then(result => {
      locationPermission = result.response === 0;
      locationPromptShown = false;
      callback(locationPermission);
    }).catch(() => { locationPromptShown = false; callback(false); });
  });

  createWindow();
  app.on('activate', () => {
    if (BrowserWindow.getAllWindows().length === 0) createWindow();
  });
});

app.on('window-all-closed', () => {
  if (process.platform !== 'darwin') app.quit();
});
