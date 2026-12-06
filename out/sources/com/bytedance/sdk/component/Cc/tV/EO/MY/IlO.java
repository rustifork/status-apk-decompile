package com.bytedance.sdk.component.Cc.tV.EO.MY;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.Cc.tV.EO.vCE;
import com.bytedance.sdk.component.utils.Bc;
import com.bytedance.sdk.component.utils.oeT;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.Cc.tV.EO.MY.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0229IlO {
        void IlO();

        void IlO(Drawable drawable);

        void IlO(byte[] bArr);
    }

    public void IlO(byte[] bArr, vCE vce, InterfaceC0229IlO interfaceC0229IlO) {
        if (Build.VERSION.SDK_INT <= 30) {
            IlO(bArr, interfaceC0229IlO, vce);
        } else {
            IlO(bArr, interfaceC0229IlO);
        }
    }

    public void IlO(byte[] bArr, InterfaceC0229IlO interfaceC0229IlO) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            if (interfaceC0229IlO != null) {
                interfaceC0229IlO.IlO(bArr);
                return;
            }
            return;
        }
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (interfaceC0229IlO != null) {
                interfaceC0229IlO.IlO(drawableDecodeDrawable);
            }
        } catch (Throwable th) {
            oeT.EO("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0229IlO != null) {
                interfaceC0229IlO.IlO();
            }
        }
    }

    private void IlO(final byte[] bArr, final InterfaceC0229IlO interfaceC0229IlO, final vCE vce) {
        try {
            vce.lEW().submit(new Runnable() { // from class: com.bytedance.sdk.component.Cc.tV.EO.MY.IlO.1
                @Override // java.lang.Runnable
                public void run() {
                    IlO.this.MY(bArr, vce, interfaceC0229IlO);
                }
            });
        } catch (Throwable th) {
            oeT.EO("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0229IlO != null) {
                interfaceC0229IlO.IlO();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(byte[] bArr, vCE vce, InterfaceC0229IlO interfaceC0229IlO) {
        FileOutputStream fileOutputStream = null;
        try {
            boolean zBc = vce.Bc();
            File fileIlO = Bc.IlO(vce.IlO(), zBc, zBc ? "P_GIF_MUTIL_CACHE/" : "/P_GIF_CACHE/", "P_U_GIF_FILE");
            FileOutputStream fileOutputStream2 = new FileOutputStream(fileIlO);
            try {
                fileOutputStream2.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT < 28) {
                    if (interfaceC0229IlO != null) {
                        interfaceC0229IlO.IlO(bArr);
                    }
                    try {
                        fileOutputStream2.close();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileIlO));
                if (interfaceC0229IlO != null) {
                    interfaceC0229IlO.IlO(drawableDecodeDrawable);
                }
                try {
                    fileOutputStream2.close();
                } catch (Throwable unused2) {
                }
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    oeT.IlO("PAGGifDefaultDecoder", "Gif  getSourceByFile fail : ", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (interfaceC0229IlO != null) {
                        interfaceC0229IlO.IlO();
                    }
                } catch (Throwable th2) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
