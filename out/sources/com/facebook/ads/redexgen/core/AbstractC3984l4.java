package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.common.Metadata;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3984l4 implements HK {
    public static String[] A00 = {"S2ZlE7yw63A48uwr9dQcAEYhUnBJ4Yn0", "jzjCSZ", "gN1GhDNq1ONaTY", "QUbV6eP7CXYOE5n4wRXfJJIvrecH4qk8", "luywBeNRakBazgpsmb", "EdZTTUAmlRsHtXkkAmykmZcXBm9Gnzxa", "aBS20hcvH8Cg0VDZoQaxMtYiCLoGsxgc", "2I8VYTEH9eD6qwDjwvQqiLyn0yln2Tpt"};

    public abstract Metadata A0R(C26428z c26428z, ByteBuffer byteBuffer);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    @Override // com.facebook.ads.redexgen.core.HK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Metadata A5g(C26428z c26428z) {
        boolean z;
        ByteBuffer byteBuffer = (ByteBuffer) C3M.A01(c26428z.A02);
        if (byteBuffer.position() == 0 && byteBuffer.hasArray()) {
            int iArrayOffset = byteBuffer.arrayOffset();
            String[] strArr = A00;
            if (strArr[7].charAt(18) == strArr[3].charAt(18)) {
                throw new RuntimeException();
            }
            A00[1] = "EqsX6PhC";
            if (iArrayOffset == 0) {
                z = true;
            }
        } else {
            z = false;
        }
        C3M.A07(z);
        if (c26428z.A04()) {
            return null;
        }
        return A0R(c26428z, byteBuffer);
    }
}
