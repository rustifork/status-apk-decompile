package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeSet;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.จ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0746 {

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final List f2015;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final int f2016;

    public C0746(C0767 c0767) {
        this.f2016 = c0767.f2091;
        Collections.unmodifiableList(new ArrayList(c0767.f2090));
        Collections.unmodifiableList(new ArrayList(c0767.f2089));
        Collections.unmodifiableMap(new HashMap(c0767.f2088));
        this.f2015 = Collections.unmodifiableList(new ArrayList(c0767.f2087));
        Collections.unmodifiableList(new ArrayList(c0767.f2086));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m11005() {
        String string;
        List<Integer> list = this.f2015;
        if (list.isEmpty()) {
            string = StringFog.decrypt("UiAuMA==\n", "PE9AVQ9Mcr4=\n");
        } else {
            TreeSet<Integer> treeSet = new TreeSet();
            for (Integer num : list) {
                if (num != null) {
                    treeSet.add(num);
                }
            }
            if (treeSet.isEmpty()) {
                string = StringFog.decrypt("tZW9hQ==\n", "2/rT4ExTXoA=\n");
            } else {
                StringBuilder sb = new StringBuilder();
                boolean z = true;
                for (Integer num2 : treeSet) {
                    if (!z) {
                        sb.append(AbstractJsonLexerKt.COMMA);
                    }
                    sb.append(num2);
                    z = false;
                }
                string = sb.toString();
            }
        }
        return AbstractC0542.m10928("xAezrZ1CiJTF\n", "/3TayvMj5Oc=\n", new StringBuilder().append(StringFog.decrypt("CWFAlg/DkLxF\n", "f1N75Wys4tk=\n")).append(this.f2016).append(StringFog.decrypt("UA==\n", "f/S2evRrTFU=\n")).append(13), string);
    }
}
