package com.bytedance.sdk.component.adexpress.dynamic.Cc;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.camera.core.processing.util.GLUtils;
import com.bytedance.sdk.component.adexpress.MY.hp;
import com.bytedance.sdk.component.adexpress.dynamic.Cc.MY;
import com.bytedance.sdk.component.utils.pP;
import com.facebook.react.uimanager.ViewProps;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class EV {
    private static final Set<String> IlO = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String MY;

    /* JADX WARN: Removed duplicated region for block: B:226:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0474 A[Catch: Exception -> 0x0485, JSONException -> 0x0489, TryCatch #2 {JSONException -> 0x0489, blocks: (B:185:0x03b9, B:187:0x03e7, B:189:0x03ec, B:191:0x03f4, B:199:0x0409, B:201:0x0410, B:203:0x041c, B:205:0x0424, B:208:0x042b, B:212:0x0435, B:218:0x0449, B:220:0x0451, B:222:0x0457, B:224:0x045f, B:236:0x0485, B:227:0x0469, B:229:0x0474, B:234:0x047e, B:214:0x043e), top: B:282:0x03b9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MY.EO IlO(String str, String str2, String str3, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew, double d, int i2, double d2, String str4, hp hpVar) {
        int i3;
        String strOptString;
        int i4;
        int i5;
        float f;
        float f2;
        com.bytedance.sdk.component.adexpress.dynamic.tV.vCE vceCc;
        String str5 = str;
        int i6 = i;
        String strTV = hpVar.tV();
        int iBc = hpVar.Bc();
        if (com.bytedance.sdk.component.adexpress.tV.MY() && i2 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new MY.EO(0.0f, 0.0f);
        }
        MY.EO eo = new MY.EO();
        if (str5.startsWith("<svg") || IlO.contains(str2)) {
            try {
                if ("close".equals(str2) || (com.bytedance.sdk.component.adexpress.tV.MY() && "close-fill".equals(str2))) {
                    float fOptDouble = (float) new JSONObject(str3).optDouble("fontSize");
                    eo.IlO = fOptDouble;
                    eo.MY = fOptDouble;
                    return eo;
                }
            } catch (Exception unused) {
            }
            eo.IlO = 10.0f;
            eo.MY = 10.0f;
            return eo;
        }
        if ("logo".equals(str2)) {
            if (!com.bytedance.sdk.component.adexpress.tV.MY() && ((!TextUtils.isEmpty(str5) && str5.contains("adx:")) || MY())) {
                if (MY()) {
                    return IlO(eo, str5, str3, MY);
                }
                return IlO(eo, str5, str3, "");
            }
            eo.IlO = "union".equals(str5) ? 14.0f : 20.0f;
            eo.MY = 10.0f;
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                String strTl = hpVar.tl();
                if ("union".equals(str5) && TextUtils.isEmpty(strTl)) {
                    eo.IlO = 0.0f;
                }
                String str6 = str2 + str5;
                float fMY = (float) MY(str3);
                if (str6.contains("logoad")) {
                    String strOOq = hpVar.OOq();
                    if (TextUtils.isEmpty(strOOq)) {
                        eo.IlO = 0.0f;
                    } else {
                        return IlO(strOOq, str3);
                    }
                }
                eo.MY = fMY;
                return eo;
            }
        } else {
            if ("development-name".equals(str2)) {
                i3 = iBc;
                str5 = pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_text_privacy_development") + str5;
            } else {
                i3 = iBc;
            }
            if ("app-version".equals(str2)) {
                strOptString = "";
                str5 = pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_text_privacy_app_version") + str5;
            } else {
                strOptString = "";
            }
            if ("score-count".equals(str2)) {
                try {
                    i4 = Integer.parseInt(str5);
                } catch (NumberFormatException unused2) {
                    i4 = 0;
                }
                if (com.bytedance.sdk.component.adexpress.tV.MY() && i4 < 0) {
                    return new MY.EO(0.0f, 0.0f);
                }
                return IlO("(" + String.format(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_comment_num"), Integer.valueOf(i4)) + ")", str3);
            }
            if ("score-count-type-2".equals(str2)) {
                try {
                    i5 = Integer.parseInt(str5);
                } catch (NumberFormatException unused3) {
                    i5 = 0;
                }
                if (com.bytedance.sdk.component.adexpress.tV.MY() && i5 < 0) {
                    return new MY.EO(0.0f, 0.0f);
                }
                return IlO("(" + String.format(new DecimalFormat("###,###,###").format(i5), Integer.valueOf(i5)) + ")", str3);
            }
            if ("feedback-dislike".equals(str2)) {
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    MY.EO eo2 = new MY.EO();
                    float fMY2 = (float) MY(str3);
                    eo2.IlO = fMY2;
                    eo2.MY = fMY2;
                    return eo2;
                }
                return IlO(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_feedback"), str3);
            }
            if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
                if (!hpVar.IlO() || !com.bytedance.sdk.component.adexpress.tV.vCE.MY(strTV)) {
                    if (d < 10.0d) {
                        return IlO("0S", str3);
                    }
                    return IlO("00S", str3);
                }
                if (((int) (d + 0.5d)) - i3 < 10) {
                    if (!com.bytedance.sdk.component.adexpress.tV.MY()) {
                        return IlO(String.format(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_full_skip"), "0"), str3);
                    }
                    return IlO("0s", str3);
                }
                if (!com.bytedance.sdk.component.adexpress.tV.MY()) {
                    return IlO(String.format(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_full_skip"), "00"), str3);
                }
                return IlO("00s", str3);
            }
            if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
                return IlO("| " + pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_screen_skip_tx"), str3);
            }
            if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
                return IlO("| ".concat(String.valueOf(String.format(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_full_skip_count_down"), "00"))), str3);
            }
            if ("skip-with-time-skip-btn".equals(str2)) {
                MY.EO eoIlO = IlO("| " + pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_screen_skip_tx"), str3);
                if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                    try {
                        eoIlO.MY = (float) ((((double) eoIlO.MY) * new JSONObject(str3).optDouble(ViewProps.LINE_HEIGHT)) / 1.2d);
                    } catch (Throwable unused4) {
                    }
                    eoIlO.IlO = eoIlO.MY;
                }
                return eoIlO;
            }
            if ("skip".equals(str2)) {
                return IlO(pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_screen_skip_tx"), str3);
            }
            if ("timedown".equals(str2)) {
                return IlO(GLUtils.VERSION_UNKNOWN, str3);
            }
            if ("text_star".equals(str2)) {
                if (com.bytedance.sdk.component.adexpress.tV.MY() && (d2 < 0.0d || d2 > 5.0d)) {
                    return new MY.EO(0.0f, 0.0f);
                }
                return IlO(GLUtils.VERSION_UNKNOWN, str3);
            }
            if (TextUtils.equals("privacy-detail", str2)) {
                return IlO("Permission list | Privacy policy", str3);
            }
            if ("arrowButton".equals(str2)) {
                return IlO("Download", str3);
            }
            if ("text".equals(str2) && com.bytedance.sdk.component.adexpress.tV.MY() && TextUtils.isEmpty(str5) && (vceCc = lew.NV().Cc()) != null) {
                if (vceCc.qvT() != null) {
                    strOptString = lew.NV().Cc().qvT().optString(com.bytedance.sdk.component.adexpress.tV.Bc.EO(com.bytedance.sdk.component.adexpress.tV.IlO()));
                }
                str5 = strOptString;
            }
            if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || (("source".equals(str2) && (!com.bytedance.sdk.component.adexpress.tV.MY() || !"open_ad".equals(strTV))) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2))) {
                return IlO(str5, str3);
            }
            try {
                JSONObject jSONObject = new JSONObject(str3);
                int length = str5.length();
                float fOptDouble2 = (float) jSONObject.optDouble("fontSize");
                float fOptDouble3 = (float) jSONObject.optDouble(ViewProps.LETTER_SPACING);
                float fOptDouble4 = (float) jSONObject.optDouble(ViewProps.LINE_HEIGHT);
                float fOptDouble5 = (float) jSONObject.optDouble(ViewProps.MAX_WIDTH);
                float f3 = (length * (fOptDouble2 + fOptDouble3)) - fOptDouble3;
                if ("muted".equals(str2)) {
                    eo.IlO = fOptDouble2;
                    eo.MY = fOptDouble2;
                    return eo;
                }
                if ("star".equals(str2)) {
                    if (com.bytedance.sdk.component.adexpress.tV.MY() && (d2 < 0.0d || d2 > 5.0d || i2 != 4)) {
                        return new MY.EO(0.0f, 0.0f);
                    }
                    MY.EO eoIlO2 = IlO("str", str3);
                    eoIlO2.IlO = fOptDouble2 * 5.0f;
                    return eoIlO2;
                }
                if (RewardPlus.ICON.equals(str2)) {
                    eo.IlO = fOptDouble2;
                    eo.MY = fOptDouble2;
                    return eo;
                }
                if (z) {
                    int i7 = ((int) (f3 / fOptDouble5)) + 1;
                    if (z2 && i7 >= i6) {
                        i7 = i6;
                    }
                    f = (float) (((double) (fOptDouble4 * fOptDouble2 * i7)) * 1.2d);
                } else {
                    f = (float) (((double) (fOptDouble4 * fOptDouble2)) * 1.2d);
                    if (f3 <= fOptDouble5) {
                        f2 = f3;
                        if (!"title".equals(str2) || (com.bytedance.sdk.component.adexpress.tV.MY() && "open_ad".equals(strTV) && "source".equals(str2))) {
                            try {
                                MY.EO eoIlO3 = IlO(str5.replace('\n', ' '), str3, false);
                                if (z) {
                                    int i8 = ((int) (f3 / fOptDouble5)) + 1;
                                    if (!z2 || i8 < i6) {
                                        i6 = i8;
                                    }
                                    eoIlO3.MY *= i6;
                                }
                                return eoIlO3;
                            } catch (Exception unused5) {
                            }
                        }
                        eo.IlO = f2;
                        eo.MY = f;
                    }
                }
                f2 = fOptDouble5;
                if (!"title".equals(str2)) {
                    MY.EO eoIlO32 = IlO(str5.replace('\n', ' '), str3, false);
                    if (z) {
                    }
                    return eoIlO32;
                }
            } catch (JSONException unused6) {
            }
        }
        return eo;
    }

    public static String IlO(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static MY.EO IlO(MY.EO eo, String str, String str2, String str3) {
        if (str.contains("union")) {
            eo.IlO = 0.0f;
            eo.MY = 0.0f;
            return eo;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = IlO(str);
        }
        if (TextUtils.isEmpty(str3)) {
            eo.IlO = 0.0f;
            eo.MY = 0.0f;
            return eo;
        }
        return IlO(str3, str2);
    }

    public static MY.EO IlO(String str, String str2) {
        return IlO(str, str2, false);
    }

    public static MY.EO IlO(String str, String str2, boolean z) {
        MY.EO eo = new MY.EO();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrIlO = IlO(str, (float) MY(str2), z);
            eo.IlO = iArrIlO[0];
            eo.MY = iArrIlO[1];
            if (jSONObject.optDouble(ViewProps.LINE_HEIGHT, 1.0d) == 0.0d) {
                eo.MY = 0.0f;
            }
        } catch (Exception unused) {
        }
        return eo;
    }

    public static double MY(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString("fontSize"));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] IlO(String str, float f, boolean z) {
        int[] iArrMY = MY(str, f, z);
        return new int[]{com.bytedance.sdk.component.adexpress.tV.Bc.MY(com.bytedance.sdk.component.adexpress.tV.IlO(), iArrMY[0]), com.bytedance.sdk.component.adexpress.tV.Bc.MY(com.bytedance.sdk.component.adexpress.tV.IlO(), iArrMY[1])};
    }

    public static int[] MY(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.tV.IlO());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static String IlO() {
        return MY;
    }

    public static boolean MY() {
        return !TextUtils.isEmpty(MY);
    }
}
