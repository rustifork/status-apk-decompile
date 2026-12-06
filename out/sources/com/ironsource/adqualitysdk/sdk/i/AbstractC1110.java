package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.GMTDateParser;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ῐ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1110 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f3273 = StringFog.decrypt("nh1+c1Mdrns=\n", "0HgKJid0wgg=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static C0885 m11209(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod(StringFog.decrypt("bwWP\n", "KEDbtTeVl1w=\n"));
            String str2 = AbstractC0401.f905;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String strM11212 = m11212(httpURLConnection, (String) null);
            int responseCode = httpURLConnection.getResponseCode();
            String responseMessage = httpURLConnection.getResponseMessage();
            if (responseCode >= 400) {
                httpURLConnection.disconnect();
            }
            return new C0885(strM11212, responseCode, responseMessage, SystemClock.elapsedRealtime() - jElapsedRealtime);
        } catch (Throwable th) {
            String str3 = f3273;
            AbstractC0522.m10910(str3, str3, StringFog.decrypt("m4dtr4ZoeniwkXauk2hueKrVbaWFPWxuqs8/\n", "3vUfwPRICR0=\n") + th.getLocalizedMessage(), th, null, false);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11212(HttpURLConnection httpURLConnection, String str) {
        InputStream inputStream;
        BufferedReader bufferedReader;
        StringBuffer stringBuffer;
        String string = null;
        if (str != null) {
            C5094y c5094y = C0856.f2326.f2329;
            if (c5094y == null) {
                AbstractC0522.m10903(f3273, StringFog.decrypt("BJ5AumEhhn80/3GFIDSIZD2+ZockecluMLFqhDVijWgyrX2bNWKbaCKva4UyJ8lrPq0kmSQznGgi\nq02PfA==\n", "Ud8E60FC6Q0=\n") + str);
                return null;
            }
            try {
                if (httpURLConnection.getResponseCode() == 200) {
                    String strM11213 = m11213(httpURLConnection, str, c5094y);
                    if (strM11213 != null) {
                        return strM11213;
                    }
                    AbstractC0522.m10903(f3273, StringFog.decrypt("FHdNhVqj9ZwxWWenH/H0iiJEcKQOuP+BYVBovRa09NRhRGynCr7+nCQWa7seqLCGMhZnoRa9sMcy\nQnuxG7ywji1EbLUeqLCMLlh6oRe09MY=\n", "QTYJ1HrRkO8=\n"));
                    return null;
                }
            } catch (IOException e) {
                String str2 = f3273;
                AbstractC0522.m10904(str2, str2, StringFog.decrypt("4cDmUxYZeruTxvpHHFdqttbG/gMfFmCy1sG5AwwEYLDUheVPGB5n/sHA9EdDVw==\n", "s6WVI3l3Cd4=\n") + e.getMessage(), false);
            }
        }
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                stringBuffer = new StringBuffer();
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                try {
                    String str3 = f3273;
                    AbstractC0522.m10910(str3, str3, StringFog.decrypt("k71ztngjl2Wiu2i3bSOCZaW/brd5Zg==\n", "1s8B2QoD8AA=\n"), th3, null, false);
                } finally {
                    m11216(inputStream);
                    m11216(bufferedReader);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            Throwable th32 = th;
            String str32 = f3273;
            AbstractC0522.m10910(str32, str32, StringFog.decrypt("k71ztngjl2Wiu2i3bSOCZaW/brd5Zg==\n", "1s8B2QoD8AA=\n"), th32, null, false);
            return string;
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            if (stringBuffer.length() > 0) {
                stringBuffer.append('\r');
            }
            stringBuffer.append(line);
            return string;
        }
        string = stringBuffer.toString();
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1325 m11211(HttpURLConnection httpURLConnection, JSONObject jSONObject, String str, C5052d0 c5052d0, Context context) throws UnsupportedEncodingException {
        String str2;
        String str3;
        C5094y c5094y;
        if (c5052d0 != null && context != null) {
            if (!TextUtils.isEmpty(c5052d0.f409)) {
                str2 = c5052d0.f409;
            } else {
                str2 = c5052d0.f408;
            }
            if (str2 != null && !str2.trim().isEmpty()) {
                if (str == null || str.isEmpty()) {
                    str3 = null;
                } else {
                    try {
                        String path = new URL(str).getPath();
                        if (path != null && !path.isEmpty()) {
                            String strReplaceFirst = path.replaceFirst(StringFog.decrypt("LKc=\n", "cohm7c1YsK4=\n"), "");
                            int iLastIndexOf = strReplaceFirst.lastIndexOf(47);
                            if (iLastIndexOf >= 0) {
                                strReplaceFirst = strReplaceFirst.substring(iLastIndexOf + 1);
                            }
                            if (!strReplaceFirst.isEmpty()) {
                                str3 = strReplaceFirst;
                            }
                        }
                    } catch (MalformedURLException unused) {
                    }
                }
                if (str3 == null || (c5094y = C0856.f2326.f2329) == null) {
                    return null;
                }
                String string = UUID.randomUUID().toString();
                byte[] bytes = m11214(jSONObject).getBytes(StringFog.decrypt("iPLUooQ=\n", "3aaSj7yv1lk=\n"));
                C0746 c0746 = c5094y.f615;
                C1318 c1318 = c5094y.f619;
                c1318.getClass();
                try {
                    byte[] bArrM11169 = c1318.f4002.m11169();
                    C0444 c0444M11224 = c1318.f4003.m11224();
                    byte[] bArr = new byte[12];
                    c1318.f4003.f3281.nextBytes(bArr);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    byte[] bArrM10887 = AbstractC0452.m10887(bytes);
                    byte[] bArrM11225 = c1318.f4003.m11225(c0444M11224.f977, bArrM11169);
                    byte[] bArr2 = C1112.f3275;
                    byte[] bArr3 = new byte[bArr2.length + 3];
                    System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                    bArr3[bArr2.length] = (byte) 0;
                    bArr3[bArr2.length + 1] = (byte) 1;
                    bArr3[bArr2.length + 2] = (byte) 2;
                    byte[] bArrM11226 = c1318.f4003.m11226(bArrM11225, bArr, bArr3);
                    byte[] bArrM11322 = c1318.m11322(str3, string, jCurrentTimeMillis, c0746);
                    byte[] bArrM11321 = C1318.m11321(jCurrentTimeMillis, bArr, c0444M11224.f976, bArrM11322, c1318.f4003.m11223(bArrM11226, bArr, bArrM10887, bArrM11322).f996);
                    c5094y.f622.getClass();
                    C1208 c1208 = new C1208(string, bArrM11225, System.currentTimeMillis());
                    C0739 c0739 = c5094y.f618;
                    c0739.getClass();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Iterator it = c0739.f2008.entrySet().iterator();
                    while (it.hasNext()) {
                        if (jCurrentTimeMillis2 - ((C1208) ((Map.Entry) it.next()).getValue()).f3690 > c0739.f2009) {
                            it.remove();
                        }
                    }
                    c0739.f2008.put(c1208.f3692, c1208);
                    httpURLConnection.setRequestProperty(StringFog.decrypt("USd/rURhZBtGMWG8\n", "EkgR2SEPEDY=\n"), StringFog.decrypt("J6HC3Yilc+QvvtyejqVm9TL8wcWTo3P9\n", "RtGyseHGEpA=\n"));
                    httpURLConnection.setRequestProperty(StringFog.decrypt("l2YkrmsT\n", "1gVHyxtnyes=\n"), StringFog.decrypt("Ci/n4GYWP3ACMPmjYBYqYR9y5Ph9ED9p\n", "a1+XjA91XgQ=\n"));
                    httpURLConnection.setRequestProperty(StringFog.decrypt("DvS4nA==\n", "dtnX74fIJH4=\n"), StringFog.decrypt("eA==\n", "GawmLbhcxpg=\n"));
                    httpURLConnection.setDoOutput(true);
                    return new C1325(bArrM11321, string);
                } catch (Exception e) {
                    throw new RuntimeException(StringFog.decrypt("ALmMkMZw/Rsp+IeJyni5TyO2k5nPe60K\n", "Rtjl/KMU3W8=\n"), e);
                }
            }
            String strDecrypt = StringFog.decrypt("lq6bM/rGCuiB4dQgqtEg4J2I3w==\n", "+MG7Uoq2QY0=\n");
            String str4 = f3273;
            AbstractC0522.m10910(str4, str4, AbstractC0542.m10928("GwniVnOC9682C/5BbIL3uD0Z+V1vgvvqNgf4GG+Tua4xBusYdYLt6g==\n", "WGiMOBz218o=\n", new StringBuilder(), strDecrypt), null, null, true);
            return null;
        }
        String strDecrypt2 = StringFog.decrypt("2VOGZ0TJUdLYUsB7UIxM45dfyXxDyVvl\n", "tzymEjesI5E=\n");
        String str5 = f3273;
        AbstractC0522.m10910(str5, str5, AbstractC0542.m10928("GwniVnOC9682C/5BbIL3uD0Z+V1vgvvqNgf4GG+Tua4xBusYdYLt6g==\n", "WGiMOBz218o=\n", new StringBuilder(), strDecrypt2), null, null, true);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0885 m11210(JSONObject jSONObject, String str, C5052d0 c5052d0, Context context, boolean z) {
        C1325 c1325M11211;
        byte[] bArrM11217;
        String str2;
        try {
            HttpURLConnection httpURLConnectionM11215 = m11215(str);
            if (z) {
                try {
                    c1325M11211 = m11211(httpURLConnectionM11215, jSONObject, str, c5052d0, context);
                } catch (Exception e) {
                    String str3 = f3273;
                    AbstractC0522.m10904(str3, str3, StringFog.decrypt("+G6rcl3jtkvSbuhzT/qyUthk6G9Ws6RD1GytZAizt1HUbq8gVP+jS9M66A==\n", "vQDIACSTwiI=\n") + e.getMessage(), false);
                }
                if (c1325M11211 != null) {
                    bArrM11217 = c1325M11211.f4011;
                    str2 = c1325M11211.f4010;
                } else {
                    str2 = null;
                    bArrM11217 = null;
                }
            }
            if (bArrM11217 == null) {
                bArrM11217 = m11217(httpURLConnectionM11215, jSONObject);
            }
            String str4 = AbstractC0401.f905;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            httpURLConnectionM11215.connect();
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnectionM11215.getOutputStream());
            try {
                dataOutputStream.write(bArrM11217);
                dataOutputStream.flush();
                dataOutputStream.close();
                String strM11212 = m11212(httpURLConnectionM11215, str2);
                int responseCode = httpURLConnectionM11215.getResponseCode();
                String responseMessage = httpURLConnectionM11215.getResponseMessage();
                if (responseCode >= 400) {
                    httpURLConnectionM11215.disconnect();
                }
                return new C0885(strM11212, responseCode, responseMessage, SystemClock.elapsedRealtime() - jElapsedRealtime);
            } finally {
            }
        } catch (Throwable th) {
            String str5 = f3273;
            AbstractC0522.m10910(str5, str5, StringFog.decrypt("qbWuI6c36sqCo7UisjfpwJ+z/D6wZuzKn7PmbA==\n", "7MfcTNUXma8=\n") + th.getLocalizedMessage(), th, null, false);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m11217(HttpURLConnection httpURLConnection, JSONObject jSONObject) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        Exception e;
        Throwable th;
        String strM11214 = m11214(jSONObject);
        byte[] bytes = strM11214.getBytes(StringFog.decrypt("uvE6MHY=\n", "76V8HU6kwbw=\n"));
        if (strM11214.length() <= 256) {
            return bytes;
        }
        httpURLConnection.setRequestProperty(StringFog.decrypt("95e5SKG7UdjxlrRToLxLkg==\n", "tPjXPMTVJfU=\n"), StringFog.decrypt("PrjINw==\n", "WcKhR3f8veY=\n"));
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bytes);
                gZIPOutputStream.flush();
                gZIPOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } catch (Exception e2) {
                e = e2;
                try {
                    throw new RuntimeException(e);
                } catch (Throwable th2) {
                    th = th2;
                    gZIPOutputStream2 = gZIPOutputStream;
                    gZIPOutputStream = gZIPOutputStream2;
                    th = th;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (gZIPOutputStream != null) {
                }
                throw th;
            }
        } catch (Exception e3) {
            gZIPOutputStream = null;
            e = e3;
        } catch (Throwable th4) {
            th = th4;
            gZIPOutputStream = gZIPOutputStream2;
            th = th;
            if (gZIPOutputStream != null) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static HttpURLConnection m11215(String str) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(StringFog.decrypt("2+md3g==\n", "i6bOilVfKEQ=\n"));
        httpURLConnection.setRequestProperty(StringFog.decrypt("84SQrqCcG4zkko6/\n", "sOv+2sXyb6E=\n"), StringFog.decrypt("NT+Dzsh7d1E9IJ2Ny2t5S29vkMrAamVAIHKG1sc1Lg==\n", "VE/zoqEYFiU=\n"));
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setReadTimeout(60000);
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11213(HttpURLConnection httpURLConnection, String str, C5094y c5094y) {
        Throwable th;
        InputStream inputStream;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                int contentLength = httpURLConnection.getContentLength();
                if (contentLength <= 0) {
                    contentLength = 65536;
                }
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(contentLength);
                try {
                    byte[] bArr = new byte[65536];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, i);
                    }
                    byte[] bArrM10864 = c5094y.m10864(byteArrayOutputStream2.toByteArray(), str);
                    if (bArrM10864 == null) {
                        AbstractC0522.m10903(f3273, StringFog.decrypt("u8Oed91Zg1ic+6pSr1iVS4HsqUPdT4NPm/C0Q5kdiE6C7g==\n", "7oLaJv095js=\n"));
                        m11216(inputStream);
                        m11216(byteArrayOutputStream2);
                        return null;
                    }
                    String str2 = new String(bArrM10864, StringFog.decrypt("6Xb5Ciw=\n", "vCK/JxQCtXQ=\n"));
                    m11216(inputStream);
                    m11216(byteArrayOutputStream2);
                    return str2;
                } catch (Throwable th3) {
                    th2 = th3;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        String str3 = f3273;
                        AbstractC0522.m10903(str3, StringFog.decrypt("Z18DOTYTzzhCcSkbc0HOLlFsPhhiCMUlEngmAXoEznES\n", "Mh5HaBZhqks=\n") + th2.getMessage());
                        AbstractC0522.m10910(str3, str3, StringFog.decrypt("r0mLniPAPjCeT5CfNs89MIlJgIEliTcyykmcgiGPNyaP\n", "6jv58VHgWVU=\n"), th2, null, false);
                        return null;
                    } finally {
                        m11216(inputStream);
                        m11216(byteArrayOutputStream);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                byteArrayOutputStream = null;
                String str32 = f3273;
                AbstractC0522.m10903(str32, StringFog.decrypt("Z18DOTYTzzhCcSkbc0HOLlFsPhhiCMUlEngmAXoEznES\n", "Mh5HaBZhqks=\n") + th2.getMessage());
                AbstractC0522.m10910(str32, str32, StringFog.decrypt("r0mLniPAPjCeT5CfNs89MIlJgIEliTcyykmcgiGPNyaP\n", "6jv58VHgWVU=\n"), th2, null, false);
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11216(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11214(JSONObject jSONObject) {
        String strM10935;
        String string = jSONObject.toString();
        String str = AbstractC0723.f1880;
        try {
            Mac mac = Mac.getInstance(new String(new char[]{'H', GMTDateParser.MINUTES, 'a', 'c', 'S', 'H', 'A', '1'}));
            mac.init(new SecretKeySpec(AbstractC0723.f1879.getBytes(StringFog.decrypt("dfCB0Vg=\n", "IKTH/GAIIlE=\n")), mac.getAlgorithm()));
            strM10935 = AbstractC0588.m10935(mac.doFinal(string.replaceAll(ServerSentEventKt.SPACE, "").replaceAll("\n", "").getBytes(StringFog.decrypt("JH5jYUk=\n", "cSolTHFUdXM=\n"))));
        } catch (Exception e) {
            AbstractC0522.m10901(AbstractC0723.f1880, StringFog.decrypt("7UGyFWUvZA==\n", "qDPAehcVRAo=\n") + e.getLocalizedMessage());
            strM10935 = null;
        }
        return AbstractC1169.m11281("LeM=\n", "D57WzZJ2uH4=\n", AbstractC0701.m10990("LMu75rn2Ww==\n", "AOnTlZvMeVc=\n", new StringBuilder().append(string.substring(0, string.lastIndexOf(125))), strM10935));
    }
}
