package com.google.android.gms.internal.p002firebaseauthapi;

import expo.modules.securestore.encryptors.AESEncryptor;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@24.0.1 */
/* JADX INFO: loaded from: classes12.dex */
final class zzgu extends ThreadLocal<Cipher> {
    @Override // java.lang.ThreadLocal
    protected final /* synthetic */ Cipher initialValue() {
        return zza();
    }

    private static Cipher zza() {
        try {
            return zzzj.zza.zza(AESEncryptor.AES_CIPHER);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    zzgu() {
    }
}
