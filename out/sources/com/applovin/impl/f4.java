package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.shadow.okhttp3.OkHttpClient;
import com.applovin.shadow.okhttp3.Request;
import com.applovin.shadow.okhttp3.Response;
import com.applovin.shadow.okhttp3.ResponseBody;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.i18n.ErrorBundle;

/* JADX INFO: loaded from: classes9.dex */
public class f4 implements i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.l f4751a;
    private final com.applovin.impl.sdk.p b;
    private final AtomicReference c = new AtomicReference();

    public f4(com.applovin.impl.sdk.l lVar) {
        this.f4751a = lVar;
        this.b = lVar.Q();
    }

    private OkHttpClient a() {
        Object objBuild = this.c.get();
        if (objBuild == null) {
            synchronized (this.c) {
                objBuild = this.c.get();
                if (objBuild == null) {
                    OkHttpClient.Builder builder = new OkHttpClient.Builder();
                    long jIntValue = ((Integer) this.f4751a.a(z4.W2)).intValue();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    objBuild = builder.connectTimeout(jIntValue, timeUnit).readTimeout(((Integer) this.f4751a.a(z4.X2)).intValue(), timeUnit).followRedirects(true).followSslRedirects(true).build();
                    if (objBuild == null) {
                        objBuild = this.c;
                    }
                    this.c.set(objBuild);
                }
            }
        }
        if (objBuild == this.c) {
            objBuild = null;
        }
        return (OkHttpClient) objBuild;
    }

    @Override // com.applovin.impl.i2
    public InputStream a(String str, Map map) throws IOException {
        Response responseExecute = a().newCall(new Request.Builder().url(str).get().build()).execute();
        int iCode = responseExecute.code();
        this.f4751a.E().a("loadResource", str, iCode, responseExecute.message());
        if (s0.a(iCode)) {
            return null;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.b.a("OkHttpLoader", "Opened stream to resource " + str);
        }
        ResponseBody responseBodyBody = responseExecute.body();
        if (responseBodyBody == null) {
            return null;
        }
        HashMap<String, String> mapHashMap = CollectionUtils.hashMap("url", str);
        mapHashMap.putAll(map);
        CollectionUtils.putStringIfValid("source", "OkHttpLoader", mapHashMap);
        CollectionUtils.putStringIfValid(ErrorBundle.DETAIL_ENTRY, responseExecute.protocol().name(), mapHashMap);
        this.f4751a.g().d(f2.Q, mapHashMap);
        return responseBodyBody.byteStream();
    }
}
