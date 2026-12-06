package com.inmobi.media;

import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Ol {
    public static JSONObject a(List results) {
        Intrinsics.checkNotNullParameter(results, "results");
        JSONObject jSONObject = new JSONObject();
        Iterator it = results.iterator();
        while (it.hasNext()) {
            El el = (El) it.next();
            if (el instanceof Bl) {
                try {
                    AbstractC5037zl abstractC5037zl = ((Bl) el).b;
                    if (abstractC5037zl instanceof C5009yl) {
                        jSONObject.put(((Bl) el).f5791a, ((C5009yl) abstractC5037zl).f6846a);
                    } else {
                        if (!(abstractC5037zl instanceof C4982xl)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        jSONObject.put(((Bl) el).f5791a, ((C4982xl) abstractC5037zl).f6821a);
                    }
                } catch (Exception e) {
                    String str = "Failed to merge payload for '" + ((Bl) el).f5791a + "': " + e.getMessage();
                }
            }
        }
        return jSONObject;
    }
}
