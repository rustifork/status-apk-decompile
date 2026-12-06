package com.tiktok.open.sdk.share;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: ShareRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/tiktok/open/sdk/share/Format;", "", "format", "", "(Ljava/lang/String;II)V", "getFormat", "()I", "DEFAULT", "GREEN_SCREEN", "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum Format {
    DEFAULT(0),
    GREEN_SCREEN(1);

    private final int format;

    Format(int i) {
        this.format = i;
    }

    public final int getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static Format[] valuesCustom() {
        Format[] formatArrValuesCustom = values();
        return (Format[]) Arrays.copyOf(formatArrValuesCustom, formatArrValuesCustom.length);
    }
}
