package com.bytedance.sdk.component.Cc.EO.IlO.IlO;

import android.util.Log;
import com.bytedance.sdk.component.Cc.EO.IlO.IlO.IlO;
import com.bytedance.sdk.component.utils.NV;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements com.bytedance.sdk.component.Cc.EO {
    private long IlO;
    private IlO MY;

    public MY(File file, long j, ExecutorService executorService) {
        this.IlO = j;
        try {
            this.MY = IlO.IlO(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.toString());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.Cc.EO
    public InputStream IlO(String str) throws Throwable {
        IlO ilO = this.MY;
        if (ilO == null) {
            return null;
        }
        try {
            IlO.EO eoIlO = ilO.IlO(str);
            if (eoIlO != null) {
                return eoIlO.IlO(0);
            }
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean IlO(String str, byte[] bArr) throws Throwable {
        Closeable closeable;
        IlO.C0227IlO c0227IlOMY;
        IlO ilO = this.MY;
        if (ilO == null || bArr == null || str == null) {
            return false;
        }
        Closeable closeable2 = null;
        IlO.C0227IlO c0227IlO = null;
        try {
            try {
                c0227IlOMY = ilO.MY(str);
            } catch (IOException e) {
                e = e;
                closeable = null;
            }
            try {
                if (c0227IlOMY == null) {
                    Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                    NV.IlO(null);
                    return false;
                }
                OutputStream outputStreamIlO = c0227IlOMY.IlO(0);
                if (outputStreamIlO == IlO.EO) {
                    Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                    NV.IlO(outputStreamIlO);
                    return false;
                }
                outputStreamIlO.write(bArr);
                c0227IlOMY.IlO();
                this.MY.IlO();
                NV.IlO(outputStreamIlO);
                return true;
            } catch (IOException e2) {
                e = e2;
                closeable = null;
                c0227IlO = c0227IlOMY;
                try {
                    Log.w("LruCountDiskCache", e.toString());
                    if (c0227IlO != null) {
                        try {
                            c0227IlO.MY();
                        } catch (IOException unused) {
                        }
                    }
                    NV.IlO(closeable);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    NV.IlO(closeable2);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            NV.IlO(closeable2);
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    /* JADX INFO: renamed from: MY, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] IlO(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStreamIlO;
        IlO ilO = this.MY;
        InputStream inputStream = null;
        if (ilO == null || str == null) {
            return null;
        }
        try {
            IlO.EO eoIlO = ilO.IlO(str);
            if (eoIlO == null) {
                NV.IlO(null);
                NV.IlO(null);
                return null;
            }
            inputStreamIlO = eoIlO.IlO(0);
            if (inputStreamIlO != null) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = inputStreamIlO.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        } catch (IOException e) {
                            e = e;
                            Log.w("LruCountDiskCache", e.toString());
                            NV.IlO(inputStreamIlO);
                            NV.IlO(byteArrayOutputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamIlO;
                        NV.IlO(inputStream);
                        NV.IlO(byteArrayOutputStream);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    byteArrayOutputStream = null;
                    Log.w("LruCountDiskCache", e.toString());
                    NV.IlO(inputStreamIlO);
                    NV.IlO(byteArrayOutputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                    inputStream = inputStreamIlO;
                    NV.IlO(inputStream);
                    NV.IlO(byteArrayOutputStream);
                    throw th;
                }
            } else {
                byteArrayOutputStream = null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            NV.IlO(inputStreamIlO);
            NV.IlO(byteArrayOutputStream);
            return byteArray;
        } catch (IOException e3) {
            e = e3;
            inputStreamIlO = null;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            NV.IlO(inputStream);
            NV.IlO(byteArrayOutputStream);
            throw th;
        }
        Log.w("LruCountDiskCache", e.toString());
        NV.IlO(inputStreamIlO);
        NV.IlO(byteArrayOutputStream);
        return null;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public boolean MY(String str) {
        try {
            try {
                IlO.EO eoIlO = this.MY.IlO(str);
                boolean z = eoIlO != null;
                NV.IlO(eoIlO);
                return z;
            } catch (IOException e) {
                Log.w("LruCountDiskCache", e.getMessage());
                NV.IlO(null);
                return false;
            }
        } catch (Throwable th) {
            NV.IlO(null);
            throw th;
        }
    }
}
