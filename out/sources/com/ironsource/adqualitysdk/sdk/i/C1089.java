package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ỵ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1089 extends AbstractRunnableC1109 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ JSONObject f3193;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f3194;

    public C1089(ArrayList arrayList, JSONObject jSONObject) {
        this.f3194 = arrayList;
        this.f3193 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractRunnableC1109
    /* JADX INFO: renamed from: ﾒ */
    public final void mo10758() {
        for (C0620 c0620 : this.f3194) {
            JSONObject jSONObject = this.f3193;
            Context context = c0620.f1581.f1233.f4050;
            String str = AbstractC1232.f3769;
            int i = AbstractC1223.f3737;
            Intent intentPutExtra = new Intent(str).putExtra(AbstractC1232.f3761, jSONObject.toString());
            C1268 c1268M11306 = C1268.m11306(context);
            if (c1268M11306.f3896) {
                synchronized (c1268M11306.f3894) {
                    intentPutExtra.getAction();
                    String strResolveTypeIfNeeded = intentPutExtra.resolveTypeIfNeeded(c1268M11306.f3895.getContentResolver());
                    intentPutExtra.getData();
                    String scheme = intentPutExtra.getScheme();
                    intentPutExtra.getCategories();
                    boolean z = (intentPutExtra.getFlags() & 8) != 0;
                    if (z) {
                        Log.v(C1268.f3891, StringFog.decrypt("+bewGdVrd3zM8rcPyXg+\n", "q9LDdrkdHhI=\n") + strResolveTypeIfNeeded + StringFog.decrypt("HZsbnTbwo6E=\n", "Peh49VOdxoE=\n") + scheme + StringFog.decrypt("HY95WitReXBTlD8=\n", "PeAfekI/DRU=\n") + intentPutExtra);
                    }
                    ArrayList arrayList = (ArrayList) c1268M11306.f3893.get(intentPutExtra.getAction());
                    if (arrayList != null) {
                        if (z) {
                            Log.v(C1268.f3891, StringFog.decrypt("dEYBhEOof4RcVgHXDA==\n", "NSV17SzGX+g=\n") + arrayList);
                        }
                        if (arrayList.size() > 0) {
                            if (arrayList.get(0) != null) {
                                throw new ClassCastException();
                            }
                            if (!z) {
                                throw null;
                            }
                            StringFog.decrypt("RH+FDnxzpYgpf5YMfXS4myl4mAFgf7nP\n", "CR7xbRQay+8=\n");
                            throw null;
                        }
                    }
                }
            }
        }
    }
}
