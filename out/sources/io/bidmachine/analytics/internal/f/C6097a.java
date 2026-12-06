package io.bidmachine.analytics.internal.f;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECGenParameterSpec;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.f.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6097a implements InterfaceC6098b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KeyPairGenerator f10163a;

    public C6097a() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
        this.f10163a = keyPairGenerator;
    }

    @Override // io.bidmachine.analytics.internal.f.InterfaceC6098b
    public KeyPairGenerator b() {
        return this.f10163a;
    }
}
