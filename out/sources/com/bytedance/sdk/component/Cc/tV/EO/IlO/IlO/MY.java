package com.bytedance.sdk.component.Cc.tV.EO.IlO.IlO;

import com.bytedance.sdk.component.Cc.EO;
import com.bytedance.sdk.component.utils.NV;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements EO {
    private int IlO;
    private IlO MY;

    public MY(File file, long j) {
        int i = (int) j;
        this.IlO = i;
        this.MY = IlO.IlO(i, file);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.Cc.EO
    public InputStream IlO(String str) {
        IlO ilO = this.MY;
        if (ilO == null) {
            return null;
        }
        return ilO.IlO(str);
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean IlO(String str, byte[] bArr) {
        IlO ilO = this.MY;
        if (ilO == null || bArr == null || str == null) {
            return false;
        }
        return ilO.IlO(str, bArr);
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    /* JADX INFO: renamed from: MY, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] IlO(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        InputStream inputStreamIlO;
        IlO ilO = this.MY;
        if (ilO != null && str != null) {
            try {
                inputStreamIlO = ilO.IlO(str);
                if (inputStreamIlO != null) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = inputStreamIlO.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        } catch (IOException unused) {
                        } catch (Throwable th2) {
                            th = th2;
                            NV.IlO(inputStreamIlO);
                            NV.IlO(byteArrayOutputStream);
                            throw th;
                        }
                    } catch (IOException unused2) {
                        byteArrayOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream = null;
                        NV.IlO(inputStreamIlO);
                        NV.IlO(byteArrayOutputStream);
                        throw th;
                    }
                } else {
                    byteArrayOutputStream = null;
                }
                if (byteArrayOutputStream != null) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    NV.IlO(inputStreamIlO);
                    NV.IlO(byteArrayOutputStream);
                    return byteArray;
                }
            } catch (IOException unused3) {
                inputStreamIlO = null;
                byteArrayOutputStream = null;
            } catch (Throwable th4) {
                byteArrayOutputStream = null;
                th = th4;
                inputStreamIlO = null;
            }
            NV.IlO(inputStreamIlO);
            NV.IlO(byteArrayOutputStream);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    /* JADX INFO: renamed from: EO, reason: merged with bridge method [inline-methods] */
    public boolean MY(String str) {
        try {
            InputStream inputStreamIlO = this.MY.IlO(str);
            boolean z = inputStreamIlO != null;
            NV.IlO(inputStreamIlO);
            return z;
        } catch (Throwable th) {
            try {
                th.getMessage();
                return false;
            } finally {
                NV.IlO(null);
            }
        }
    }
}
