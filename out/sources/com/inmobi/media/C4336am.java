package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.am, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4336am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6341a;
    public final String b;

    public C4336am(String tableName, String tableSchema) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(tableSchema, "tableSchema");
        this.f6341a = tableName;
        this.b = tableSchema;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4336am)) {
            return false;
        }
        C4336am c4336am = (C4336am) obj;
        return Intrinsics.areEqual(this.f6341a, c4336am.f6341a) && Intrinsics.areEqual(this.b, c4336am.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f6341a.hashCode() * 31);
    }

    public final String toString() {
        return "TableInfo(tableName=" + this.f6341a + ", tableSchema=" + this.b + ")";
    }
}
