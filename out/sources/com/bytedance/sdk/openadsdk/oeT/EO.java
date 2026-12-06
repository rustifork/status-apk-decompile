package com.bytedance.sdk.openadsdk.oeT;

import android.text.TextUtils;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EO {
    private tV EO;
    private MY MY;
    private IlO tV;
    private final String IlO = "StrategyCenter";
    private int Cc = 0;
    private Runnable vCE = new Runnable() { // from class: com.bytedance.sdk.openadsdk.oeT.EO.2
        @Override // java.lang.Runnable
        public void run() {
            EO.this.MY();
        }
    };

    public EO(tV tVVar) {
        this.MY = null;
        Cc cc = new Cc(tVVar);
        this.EO = cc;
        String strEO = cc.EO();
        if (!TextUtils.isEmpty(strEO) && !strEO.startsWith("pag")) {
            strEO = "pag_".concat(String.valueOf(strEO));
        }
        this.MY = new MY(this.EO.MY(), strEO);
    }

    public void IlO(IlO ilO) {
        this.tV = ilO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY() {
        tV tVVar = this.EO;
        if (tVVar == null || tVVar.Cc() == null || this.EO.vCE() == null) {
            return;
        }
        this.EO.IlO().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oeT.EO.1
            @Override // java.lang.Runnable
            public void run() {
                OutputStream outputStream;
                EO.this.Cc++;
                try {
                    if (EO.this.tV != null) {
                        EO.this.tV.IlO();
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(EO.this.EO.Cc()).openConnection();
                    if (EO.this.EO.Bc() != null && EO.this.EO.Bc().size() > 0) {
                        for (Map.Entry<String, String> entry : EO.this.EO.Bc().entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    try {
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            outputStream.write(EO.this.EO.vCE().toString().getBytes());
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            int responseCode = httpURLConnection.getResponseCode();
                            Log.i("StrategyCenter", "executing strategy fetch");
                            if (responseCode != 200) {
                                if (EO.this.tV != null) {
                                    EO.this.tV.IlO(responseCode, httpURLConnection.getResponseMessage());
                                }
                            } else {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        stringBuffer.append(line);
                                    }
                                }
                                bufferedReader.close();
                                JSONObject jSONObjectIlO = EO.this.EO.IlO(new JSONObject(stringBuffer.toString()));
                                EO.this.MY.IlO();
                                EO.this.MY.IlO(jSONObjectIlO);
                                if (EO.this.tV != null) {
                                    EO.this.tV.MY();
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = null;
                    }
                } catch (Throwable th3) {
                    Log.e("StrategyCenter", th3.getMessage() == null ? "error " : th3.getMessage());
                    if (EO.this.tV != null) {
                        EO.this.tV.IlO(-1, th3.getMessage());
                    }
                }
                EO.this.MY.IlO("local_last_update_time", System.currentTimeMillis());
                EO.this.IlO();
            }
        });
    }

    public void IlO() {
        if (this.EO != null) {
            int i = 3600000;
            int iIlO = this.MY.IlO("req_interval", 3600000);
            long j = 0;
            long jMY = this.MY.MY("local_last_update_time", 0L);
            if (iIlO >= 600000 && iIlO <= 86400000) {
                i = iIlO;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jMY;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(jCurrentTimeMillis)));
            if (jCurrentTimeMillis >= 0) {
                long j2 = i;
                if (jCurrentTimeMillis <= j2) {
                    j = j2 - jCurrentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j)));
            this.EO.tV().removeCallbacks(this.vCE);
            if (this.Cc > 24) {
                return;
            }
            this.EO.tV().postDelayed(this.vCE, j);
        }
    }

    public int IlO(String str, int i) {
        MY my = this.MY;
        return my == null ? i : my.IlO(str, i);
    }

    public String IlO(String str, String str2) {
        MY my = this.MY;
        return my == null ? str2 : my.IlO(str, str2);
    }

    public boolean IlO(String str, boolean z) {
        MY my = this.MY;
        return my == null ? z : my.IlO(str, z);
    }
}
