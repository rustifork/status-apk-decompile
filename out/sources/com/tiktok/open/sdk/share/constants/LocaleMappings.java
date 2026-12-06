package com.tiktok.open.sdk.share.constants;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.zxing.client.result.ExpandedProductParsedResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tiktok/open/sdk/share/constants/LocaleMappings;", "", "()V", "TIKTOK_M_LOCALES", "", "", "getTIKTOK_M_LOCALES", "()Ljava/util/List;", "TIKTOK_T_LOCALES", "getTIKTOK_T_LOCALES", "tiktok-open-sdk-share_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocaleMappings {
    public static final LocaleMappings INSTANCE = new LocaleMappings();
    private static final List<String> TIKTOK_T_LOCALES = CollectionsKt.listOf((Object[]) new String[]{"JP", "KR", "MO", "KH", "ID", "LA", "MY", "MM", "PH", "TW", "TH", "VN", "NP", "LK", "BD", "PK", "SG"});
    private static final List<String> TIKTOK_M_LOCALES = CollectionsKt.listOf((Object[]) new String[]{"NF", "GM", "NO", "DK", "MG", "AQ", "CH", "OM", "WF", "SX", "QA", "FR", "UG", "CF", "AR", "DJ", "GS", "CO", "CG", "NU", "MX", "AL", "DE", "UZ", "EC", "NA", "PF", "BR", "MS", "MQ", "BM", "MF", "IT", "ZA", "MC", "BO", "EH", "NP", "GB", "YT", "AS", "AG", "VI", "YE", "MW", "IO", RequestConfiguration.MAX_AD_CONTENT_RATING_MA, "IQ", "EE", "KW", "PM", "LC", "BZ", "SH", "AW", "ST", "TL", "BT", "GN", "ML", "FO", "RU", "IE", "BH", "BJ", "KN", "SO", "KZ", "DZ", "KI", "SJ", "IM", "GA", "RS", "BL", "TK", "BW", "MT", "HT", "JM", "TG", "CX", "XK", "MR", "VG", "BG", "GP", "SN", "SR", "BQ", "PT", "US", "TM", "HK", "KM", "NZ", "TF", "LK", "VC", "VA", "BF", "IS", "AF", "HR", "FJ", "CC", "GY", "BY", "AE", "PY", "AM", "ME", "LI", "UA", "TT", "GD", "GI", "AT", "MD", "GW", "LY", "CY", "LV", "PN", "KE", "BI", "TR", "FM", "CI", "PR", "NG", "CR", "MZ", "GH", "LU", "GR", "MP", "RO", "GF", "SE", "HU", ExpandedProductParsedResult.KILOGRAM, "GT", "PE", "RW", "PS", "BA", "TZ", "VU", "GL", "VE", "CZ", "PA", "SI", "AU", "IN", "NI", "BB", "BS", "NE", "TC", ExpandedProductParsedResult.POUND, "PK", "SB", "DO", "LT", "UM", "NC", "RE", "BE", "AD", "AO", "LS", "AZ", "MV", "TO", "ER", "SA", "EG", "SL", "GE", "MH", "MN", "PW", "GQ", "MK", "IL", "CW", RequestConfiguration.MAX_AD_CONTENT_RATING_PG, "CK", "CD", "AI", "AX", "GG", "ZM", "FI", "TD", "ES", "ET", "BD", "TJ", "NL", "KY", "BN", "CN", "TN", "FK", "SZ", "GU", "ZW", "CV", "TV", "CM", "DM", "LR", "SV", "CL", "PL", "WS", "JO", "SM", "NR", "SC", "HN", "UY", "JE", "SK", "MU", "CA"});

    private LocaleMappings() {
    }

    public final List<String> getTIKTOK_T_LOCALES() {
        return TIKTOK_T_LOCALES;
    }

    public final List<String> getTIKTOK_M_LOCALES() {
        return TIKTOK_M_LOCALES;
    }
}
