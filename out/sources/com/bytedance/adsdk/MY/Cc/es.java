package com.bytedance.adsdk.MY.Cc;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class es implements HSR<Integer> {
    public static final es IlO = new es();

    private es() {
    }

    @Override // com.bytedance.adsdk.MY.Cc.HSR
    /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
    public Integer MY(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(xF.MY(jsonReader) * f));
    }
}
