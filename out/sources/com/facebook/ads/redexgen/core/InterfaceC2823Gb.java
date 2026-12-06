package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC2823Gb {
    public static final InterfaceC2823Gb A00 = new InterfaceC2823Gb() { // from class: com.facebook.ads.redexgen.X.lL
        @Override // com.facebook.ads.redexgen.core.InterfaceC2823Gb
        public final GX[] A5F() {
            return AbstractC2822Ga.A00();
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC2823Gb
        public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
            return AbstractC2822Ga.A01(this, uri, map);
        }
    };

    GX[] A5F();

    GX[] A5G(Uri uri, Map<String, List<String>> map);
}
