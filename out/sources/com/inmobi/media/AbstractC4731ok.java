package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ok, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4731ok {
    public static boolean a(Pa initRequest) {
        Intrinsics.checkNotNullParameter(initRequest, "initRequest");
        if (initRequest.c != 2) {
            return false;
        }
        String str = AbstractC4674mk.c;
        if (str == null) {
            str = AbstractC4787qk.c == 1 ? AbstractC4787qk.g.f6513a : null;
        }
        if (str == null) {
            return false;
        }
        String str2 = initRequest.b;
        if (str2 == null) {
            throw new IllegalArgumentException("Account ID must be resolved before account policy evaluation.");
        }
        if (Intrinsics.areEqual(str, str2)) {
            return false;
        }
        Kc.a((byte) 1, "InMobiSdk", "The InMobi SDK is already initialized or is initializing with a different account ID. Initialization with a different account ID is not allowed in the current app session. The SDK will continue using the existing account ID. To use a different account ID, please contact InMobi Customer Support.");
        return true;
    }

    public static EnumC4539i b(Pa initRequest) {
        Intrinsics.checkNotNullParameter(initRequest, "initRequest");
        if (initRequest.c != 2) {
            return EnumC4539i.f6481a;
        }
        String str = AbstractC4787qk.g.f6513a;
        if (str == null) {
            return EnumC4539i.f6481a;
        }
        String str2 = initRequest.b;
        if (str2 != null) {
            return Intrinsics.areEqual(str, str2) ? EnumC4539i.f6481a : AbstractC4787qk.g.b ? EnumC4539i.c : EnumC4539i.b;
        }
        throw new IllegalArgumentException("Account ID must be resolved before account policy evaluation.");
    }
}
