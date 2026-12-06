package com.facebook.ads.redexgen.core;

import com.facebook.ads.redexgen.core.InterfaceC2779Ej;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC2776Eg<T extends InterfaceC2779Ej> {
    void ADx(T t, long j, long j2, boolean z);

    void ADz(T t, long j, long j2);

    C2777Eh AE0(T t, long j, long j2, IOException iOException, int i);

    @MetaExoPlayerCustomization(type = {"MERGED"}, value = "For Media3 Migration Backward Compatibility")
    void AE3(T t, long j, long j2, int i);
}
