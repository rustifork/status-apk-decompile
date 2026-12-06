package com.inmobi.media;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Lazy;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4324aa {
    public static void a() {
        Context context;
        try {
            Iterator it = AbstractC4381ca.f6370a.iterator();
            while (it.hasNext()) {
                Jc jc = (Jc) ((WeakReference) it.next()).get();
                if (jc != null && (context = (Context) jc.f.get()) != null) {
                    CoroutineScope coroutineScope = Sc.f6162a;
                    Rc.a(new Ic(jc, context, null));
                }
            }
        } catch (Exception e) {
            Lazy lazy = Ba.f5784a;
            U9.a(e);
        }
    }
}
