import { app, BrowserWindow } from 'electron';
import path from 'path';

function createWindow() {

    const win = new BrowserWindow({
        width: 1400,
        height: 900
    });

    win.loadFile(path.join(process.cwd(), 'dist/index.html'));

    win.maximize();
}

app.whenReady().then(createWindow);