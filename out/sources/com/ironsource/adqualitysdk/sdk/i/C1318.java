package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ｉ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1318 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final C0897 f4001;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C1061 f4002;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final C1112 f4003;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final Charset f4000 = Charset.forName(StringFog.decrypt("YpuZ2Es=\n", "N8/f9XMVBAU=\n"));

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final Charset f3999 = Charset.forName(StringFog.decrypt("mLHOR4QVKtI=\n", "zeLjBtdWY5s=\n"));

    public C1318(C1112 c1112, C1061 c1061, C0897 c0897) {
        this.f4003 = c1112;
        this.f4002 = c1061;
        this.f4001 = c0897;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final byte[] m11322(String str, String str2, long j, C0746 c0746) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(StringFog.decrypt("n7Hcg1Kset+uvt8=\n", "+t+48z3FFKs=\n"), str);
            jSONObject.put(StringFog.decrypt("5Fm62s1DHvv4Uw==\n", "lz3RjKgxbZI=\n"), this.f4001.f2464);
            jSONObject.put(StringFog.decrypt("jK2T6WFmfuyF\n", "7d3joAUuH58=\n"), this.f4001.f2463);
            jSONObject.put(StringFog.decrypt("aDlj8EaUnj5+\n", "GlwShSPn6nc=\n"), str2);
            jSONObject.put(StringFog.decrypt("+aneOx5l7hv9\n", "jcCzXm0Rj3Y=\n"), j);
            jSONObject.put(StringFog.decrypt("wxhXJbxtMNDTME8hvGw=\n", "qnYjQNsfWaQ=\n"), c0746.m11005());
            return jSONObject.toString().getBytes(f4000);
        } catch (Exception e) {
            throw new RuntimeException(StringFog.decrypt("0EcPY7WH7yf5BgR6uY+rc9dnIi+asIAd\n", "liZmD9Djz1M=\n"), e);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static byte[] m11321(long j, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length + 20 + bArr2.length + 2 + bArr3.length + 4 + bArr4.length);
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.write(StringFog.decrypt("iSnqDA==\n", "3GiuXSiBzuY=\n").getBytes(f3999));
            dataOutputStream.writeByte(1);
            dataOutputStream.writeShort(1);
            dataOutputStream.writeLong(j);
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(1);
            dataOutputStream.writeByte(bArr.length);
            dataOutputStream.write(bArr);
            dataOutputStream.writeByte(bArr2.length);
            dataOutputStream.write(bArr2);
            dataOutputStream.writeShort(bArr3.length);
            dataOutputStream.write(bArr3);
            dataOutputStream.writeInt(bArr4.length);
            dataOutputStream.write(bArr4);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(StringFog.decrypt("20sMj7rIEw/yChaGrcVSF/RQAMO6wkUe8UUVhg==\n", "nSpl49+sM3s=\n"), e);
        }
    }
}
