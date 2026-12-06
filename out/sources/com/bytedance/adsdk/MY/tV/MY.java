package com.bytedance.adsdk.MY.tV;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements vCE {
    @Override // com.bytedance.adsdk.MY.tV.vCE
    public tV IlO(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new IlO(httpURLConnection);
    }
}
