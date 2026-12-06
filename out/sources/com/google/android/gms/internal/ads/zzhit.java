package com.google.android.gms.internal.ads;

import expo.modules.securestore.encryptors.AESEncryptor;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzhit extends ThreadLocal {
    zzhit() {
    }

    protected static final Cipher zza() {
        try {
            return (Cipher) zzhzz.zza.zzb(AESEncryptor.AES_CIPHER);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}
