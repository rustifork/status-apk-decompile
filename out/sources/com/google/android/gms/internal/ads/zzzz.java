package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final /* synthetic */ class zzzz implements Comparator {
    static final /* synthetic */ zzzz zza = new zzzz();

    private /* synthetic */ zzzz() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return ((zzaaj) ((List) obj).get(0)).compareTo((zzaaj) ((List) obj2).get(0));
    }
}
