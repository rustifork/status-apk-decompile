package com.ironsource.adqualitysdk.sdk.i;

import android.util.Log;
import com.ironsource.adqualitysdk.sdk.ISAdQualityLogLevel;
import com.ironsource.adqualitysdk.sdk.StringFog;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.Һ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0595 {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static final String f1514 = StringFog.decrypt("xmzG\n", "iEOHSyHn0Gk=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public boolean f1519;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public String f1522;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public String f1523;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public String f1524;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public String f1525;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public String f1526;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public String f1527;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public String f1528;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public EnumC0597 f1521 = EnumC0597.f1536;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public EnumC0604 f1520 = EnumC0604.f1551;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public long f1518 = 0;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public long f1517 = 0;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public long f1516 = 0;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public long f1515 = -1;

    public C0595(String str) {
        this.f1528 = str;
        this.f1527 = str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10941(EnumC0597 enumC0597) {
        String strM10928;
        String strDecrypt;
        this.f1521 = enumC0597;
        EnumC0597 enumC05972 = EnumC0597.f1531;
        if (enumC0597 != enumC05972) {
            this.f1520 = EnumC0604.f1551;
        }
        int iOrdinal = enumC0597.ordinal();
        if (iOrdinal == 1) {
            this.f1518 = System.currentTimeMillis();
            return;
        }
        if (iOrdinal == 2) {
            this.f1517 = System.currentTimeMillis();
            return;
        }
        if (iOrdinal == 3) {
            this.f1516 = System.currentTimeMillis();
        } else if (iOrdinal != 4 && iOrdinal != 5) {
            return;
        }
        if (this.f1527.equals(StringFog.decrypt("Ts6vtZWwnA==\n", "GavN4/zV69g=\n"))) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        String strM11281 = AbstractC1169.m11281("2WnZmV5kQN+WeJY=\n", "+Qq29zABI6s=\n", new StringBuilder().append(StringFog.decrypt("U1bJ/kCnrr5TVsn+QKej\n", "fnvk022Kg5M=\n")).append(this.f1527));
        if (this.f1526 != null) {
            strM11281 = strM11281 + this.f1526 + ServerSentEventKt.SPACE;
        }
        sb.append(sb2.append(strM11281 + StringFog.decrypt("6DAPebpkbMroMA95umQ=\n", "xR0iVJdJQec=\n")).append("\n").toString());
        String str = null;
        if (this.f1527 == null || (strDecrypt = this.f1525) == null) {
            strM10928 = null;
        } else {
            if (strDecrypt.equals(f1514) && this.f1521 != EnumC0597.f1532) {
                strDecrypt = StringFog.decrypt("/RppqaG95H7bEHk=\n", "s3UdicfYkB0=\n");
            }
            strM10928 = AbstractC0542.m10928("J1dJA/obxMV0bWIm4E0=\n", "BwQNSNptobc=\n", new StringBuilder().append(this.f1527), strDecrypt);
        }
        if (strM10928 != null) {
            sb.append(strM10928.concat("\n"));
        }
        if (this.f1524 != null && this.f1523 != null) {
            str = StringFog.decrypt("rzcNc9Lnrb2VHCggpPGqvowcNCfh5uXu\n", "/HNGU4SC384=\n") + this.f1524 + StringFog.decrypt("Fq7A\n", "NoPg89oQors=\n") + this.f1523;
        }
        if (str != null) {
            sb.append(str.concat("\n"));
        }
        StringBuilder sbAppend = new StringBuilder().append(StringFog.decrypt("03WHHTnEd00=\n", "gAHmaUy3TW0=\n"));
        EnumC0597 enumC05973 = this.f1521;
        sb.append(sbAppend.append(enumC05973 == enumC05972 ? StringFog.decrypt("3CfqnfG31Q==\n", "i2a407j5kpg=\n") : enumC05973.name()).append("\n").toString());
        EnumC0597 enumC05974 = this.f1521;
        if (enumC05974 == EnumC0597.f1533 || enumC05974 == EnumC0597.f1532) {
            String strDecrypt2 = StringFog.decrypt("Iuynpizi9hsa27KY\n", "Y4j2002On28=\n");
            AbstractC0522.m10911(strDecrypt2, strDecrypt2, sb.toString(), true);
            return;
        }
        String strM10940 = m10940(this.f1520);
        if (strM10940 != null) {
            sb.append(StringFog.decrypt("t7dcSQzMM+Da\n", "+tIvOm2rVto=\n") + strM10940);
        }
        String string = sb.toString();
        String strDecrypt3 = StringFog.decrypt("bAIc+Eyd0c1UNQnG\n", "LWZNjS3xuLk=\n");
        if (AbstractC0522.m10905()) {
            Log.w(AbstractC0522.m10907(strDecrypt3), string);
        } else if (AbstractC0522.m10906().shouldPrintLog(ISAdQualityLogLevel.WARNING)) {
            Log.w(AbstractC0522.m10907(strDecrypt3), string);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m10940(EnumC0604 enumC0604) {
        if (enumC0604 == null) {
            return null;
        }
        switch (enumC0604.ordinal()) {
            case 1:
                return String.format(StringFog.decrypt("vXg6LMZBcXj9eWk2zURxK+sraDrTXzh8/Xg6FvFrNV/tanY21lNxXdxAOinHWCJn92U6etEKPny4\nZX8ox1g=\n", "mAsaX6IqUQ4=\n"), this.f1527, this.f1525, this.f1522);
            case 2:
                return String.format(StringFog.decrypt("5IgMyrEYGKGkiV/wmj0Y8rLbRerVPVej4YJJ7dUgTaexlF7tkDcYtbjbWPGQc1u4r5VJ+oE8Sg==\n", "wfssmfVTONc=\n"), this.f1527, this.f1525);
            case 3:
                return StringFog.decrypt("Wa/0uLagCBZw7vS6urBBA3On57Hzp0cMcav+oLy2\n", "H86d1NPEKGI=\n");
            case 4:
                return StringFog.decrypt("5zX485cUEUzOdPLtlxFFXYE3/vGcFVJMziY=\n", "oVSRn/JwMTg=\n");
            case 5:
                return StringFog.decrypt("cngBcSExryBbOQ54MDbndFd2BnMhNvs7Rg==\n", "NBloHURVj1Q=\n");
            case 6:
                return StringFog.decrypt("6OAFtHduTTLY/By1ajlMcd77HKh9fQ==\n", "vY5u2hgZIxI=\n");
            case 7:
                return StringFog.decrypt("A4yckzDXXss/ipOENscR2nCNjsE73AqIIoGchSw=\n", "UOT94VWzfqg=\n");
            default:
                return null;
        }
    }
}
