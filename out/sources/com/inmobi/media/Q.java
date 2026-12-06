package com.inmobi.media;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Q implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C4490g7 c4490g7 = (C4490g7) obj2;
        C4490g7 c4490g72 = (C4490g7) obj;
        return ComparisonsKt.compareValues(Integer.valueOf(c4490g7.c * c4490g7.d), Integer.valueOf(c4490g72.c * c4490g72.d));
    }
}
