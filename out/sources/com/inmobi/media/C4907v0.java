package com.inmobi.media;

import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4907v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6761a;
    public long b;
    public Map c;
    public String d;
    public String e;
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public String j;
    public String k;

    public C4907v0(String mAdType) {
        Intrinsics.checkNotNullParameter(mAdType, "mAdType");
        this.f6761a = mAdType;
        this.b = Long.MIN_VALUE;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f = string;
        this.g = "";
        this.h = "";
        this.j = "activity";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4961x0 a() {
        String str;
        boolean z;
        if (this.b == Long.MIN_VALUE) {
            throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty");
        }
        long j = this.b;
        Map map = this.c;
        if (map == null || (str = (String) map.get("tp")) == null) {
            str = "";
        }
        C4961x0 c4961x0 = new C4961x0(j, str, this.f6761a, this.e);
        c4961x0.d = this.d;
        c4961x0.c = this.c;
        String str2 = this.g;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c4961x0.h = str2;
        String str3 = this.h;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c4961x0.i = str3;
        Map map2 = this.c;
        if (Intrinsics.areEqual(map2 != null ? (String) map2.get("ab-type") : null, "inline")) {
            if (CollectionsKt.contains(C4961x0.f6807n, map2 != null ? (String) map2.get("tp") : null)) {
                String str4 = map2 != null ? (String) map2.get("ab-ad-slot") : null;
                if (str4 != null && str4.length() != 0) {
                    z = true;
                }
            } else {
                z = false;
            }
        }
        c4961x0.j = z;
        String str5 = this.j;
        Intrinsics.checkNotNullParameter(str5, "<set-?>");
        c4961x0.k = str5;
        c4961x0.g = this.f;
        c4961x0.l = this.i;
        c4961x0.m = this.k;
        return c4961x0;
    }
}
