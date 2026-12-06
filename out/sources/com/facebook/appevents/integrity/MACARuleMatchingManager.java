package com.facebook.appevents.integrity;

import android.os.Build;
import android.os.Bundle;
import com.amazon.a.a.o.b.f;
import com.facebook.FacebookSdk;
import com.facebook.appevents.UserDataStore;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MACARuleMatchingManager.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0007J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0007J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0012\u0010\u0014\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J&\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0016j\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0007J\b\u0010\u001c\u001a\u00020\fH\u0002J\u001a\u0010\u001d\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0007J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\"\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006\""}, d2 = {"Lcom/facebook/appevents/integrity/MACARuleMatchingManager;", "", "()V", "MACARules", "Lorg/json/JSONArray;", "enabled", "", "keys", "", "", "[Ljava/lang/String;", "enable", "", "generateInfo", NativeProtocol.WEB_DIALOG_PARAMS, "Landroid/os/Bundle;", "event", "getKey", "logic", "Lorg/json/JSONObject;", "getMatchPropertyIDs", "getStringArrayList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "jsonArray", "isMatchCCRule", "ruleString", "data", "loadMACARules", "processParameters", "removeGeneratedInfo", "stringComparison", "variable", "values", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MACARuleMatchingManager {
    private static JSONArray MACARules;
    private static boolean enabled;
    public static final MACARuleMatchingManager INSTANCE = new MACARuleMatchingManager();
    private static String[] keys = {"event", "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    private MACARuleMatchingManager() {
    }

    @JvmStatic
    public static final void enable() {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            INSTANCE.loadMACARules();
            if (MACARules != null) {
                enabled = true;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
        }
    }

    private final void loadMACARules() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return;
        }
        try {
            FetchedAppSettings fetchedAppSettingsQueryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
            if (fetchedAppSettingsQueryAppSettings == null) {
                return;
            }
            MACARules = fetchedAppSettingsQueryAppSettings.getMACARuleMatchingSetting();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
        }
    }

    @JvmStatic
    public static final String getKey(JSONObject logic) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(logic, "logic");
            Iterator<String> itKeys = logic.keys();
            if (itKeys.hasNext()) {
                return itKeys.next();
            }
            return null;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0221 A[Catch: all -> 0x0374, TryCatch #0 {all -> 0x0374, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:17:0x0047, B:24:0x0062, B:25:0x0067, B:27:0x006c, B:30:0x0076, B:32:0x0091, B:35:0x009b, B:39:0x00ab, B:133:0x0221, B:135:0x0227, B:138:0x0231, B:139:0x0235, B:141:0x023b, B:42:0x00b5, B:45:0x00bf, B:47:0x00de, B:150:0x026c, B:152:0x0272, B:155:0x027c, B:156:0x0280, B:158:0x0286, B:50:0x00e8, B:53:0x00f2, B:55:0x010d, B:105:0x01bd, B:58:0x0117, B:98:0x01a1, B:61:0x0121, B:88:0x017b, B:64:0x012b, B:67:0x0135, B:124:0x0202, B:70:0x013f, B:73:0x0149, B:199:0x0340, B:76:0x0153, B:112:0x01d3, B:79:0x015d, B:82:0x0167, B:119:0x01ef, B:85:0x0171, B:92:0x018d, B:95:0x0197, B:102:0x01b3, B:109:0x01c9, B:116:0x01e5, B:121:0x01f8, B:128:0x0214, B:145:0x025f, B:162:0x02aa, B:165:0x02b4, B:169:0x02d2, B:172:0x02dc, B:174:0x02e9, B:192:0x032b, B:177:0x02f3, B:180:0x02fd, B:182:0x030d, B:185:0x0316, B:187:0x031f, B:194:0x0334, B:201:0x0349, B:204:0x0352, B:20:0x0058), top: B:211:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x026c A[Catch: all -> 0x0374, TryCatch #0 {all -> 0x0374, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:17:0x0047, B:24:0x0062, B:25:0x0067, B:27:0x006c, B:30:0x0076, B:32:0x0091, B:35:0x009b, B:39:0x00ab, B:133:0x0221, B:135:0x0227, B:138:0x0231, B:139:0x0235, B:141:0x023b, B:42:0x00b5, B:45:0x00bf, B:47:0x00de, B:150:0x026c, B:152:0x0272, B:155:0x027c, B:156:0x0280, B:158:0x0286, B:50:0x00e8, B:53:0x00f2, B:55:0x010d, B:105:0x01bd, B:58:0x0117, B:98:0x01a1, B:61:0x0121, B:88:0x017b, B:64:0x012b, B:67:0x0135, B:124:0x0202, B:70:0x013f, B:73:0x0149, B:199:0x0340, B:76:0x0153, B:112:0x01d3, B:79:0x015d, B:82:0x0167, B:119:0x01ef, B:85:0x0171, B:92:0x018d, B:95:0x0197, B:102:0x01b3, B:109:0x01c9, B:116:0x01e5, B:121:0x01f8, B:128:0x0214, B:145:0x025f, B:162:0x02aa, B:165:0x02b4, B:169:0x02d2, B:172:0x02dc, B:174:0x02e9, B:192:0x032b, B:177:0x02f3, B:180:0x02fd, B:182:0x030d, B:185:0x0316, B:187:0x031f, B:194:0x0334, B:201:0x0349, B:204:0x0352, B:20:0x0058), top: B:211:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x032b A[Catch: all -> 0x0374, TryCatch #0 {all -> 0x0374, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:17:0x0047, B:24:0x0062, B:25:0x0067, B:27:0x006c, B:30:0x0076, B:32:0x0091, B:35:0x009b, B:39:0x00ab, B:133:0x0221, B:135:0x0227, B:138:0x0231, B:139:0x0235, B:141:0x023b, B:42:0x00b5, B:45:0x00bf, B:47:0x00de, B:150:0x026c, B:152:0x0272, B:155:0x027c, B:156:0x0280, B:158:0x0286, B:50:0x00e8, B:53:0x00f2, B:55:0x010d, B:105:0x01bd, B:58:0x0117, B:98:0x01a1, B:61:0x0121, B:88:0x017b, B:64:0x012b, B:67:0x0135, B:124:0x0202, B:70:0x013f, B:73:0x0149, B:199:0x0340, B:76:0x0153, B:112:0x01d3, B:79:0x015d, B:82:0x0167, B:119:0x01ef, B:85:0x0171, B:92:0x018d, B:95:0x0197, B:102:0x01b3, B:109:0x01c9, B:116:0x01e5, B:121:0x01f8, B:128:0x0214, B:145:0x025f, B:162:0x02aa, B:165:0x02b4, B:169:0x02d2, B:172:0x02dc, B:174:0x02e9, B:192:0x032b, B:177:0x02f3, B:180:0x02fd, B:182:0x030d, B:185:0x0316, B:187:0x031f, B:194:0x0334, B:201:0x0349, B:204:0x0352, B:20:0x0058), top: B:211:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0340 A[Catch: all -> 0x0374, TryCatch #0 {all -> 0x0374, blocks: (B:5:0x000a, B:8:0x001b, B:11:0x0036, B:17:0x0047, B:24:0x0062, B:25:0x0067, B:27:0x006c, B:30:0x0076, B:32:0x0091, B:35:0x009b, B:39:0x00ab, B:133:0x0221, B:135:0x0227, B:138:0x0231, B:139:0x0235, B:141:0x023b, B:42:0x00b5, B:45:0x00bf, B:47:0x00de, B:150:0x026c, B:152:0x0272, B:155:0x027c, B:156:0x0280, B:158:0x0286, B:50:0x00e8, B:53:0x00f2, B:55:0x010d, B:105:0x01bd, B:58:0x0117, B:98:0x01a1, B:61:0x0121, B:88:0x017b, B:64:0x012b, B:67:0x0135, B:124:0x0202, B:70:0x013f, B:73:0x0149, B:199:0x0340, B:76:0x0153, B:112:0x01d3, B:79:0x015d, B:82:0x0167, B:119:0x01ef, B:85:0x0171, B:92:0x018d, B:95:0x0197, B:102:0x01b3, B:109:0x01c9, B:116:0x01e5, B:121:0x01f8, B:128:0x0214, B:145:0x025f, B:162:0x02aa, B:165:0x02b4, B:169:0x02d2, B:172:0x02dc, B:174:0x02e9, B:192:0x032b, B:177:0x02f3, B:180:0x02fd, B:182:0x030d, B:185:0x0316, B:187:0x031f, B:194:0x0334, B:201:0x0349, B:204:0x0352, B:20:0x0058), top: B:211:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    @JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean stringComparison(String variable, JSONObject values, Bundle data) {
        Object obj;
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(variable, "variable");
            Intrinsics.checkNotNullParameter(values, "values");
            String key = getKey(values);
            if (key == null) {
                return false;
            }
            String string = values.get(key).toString();
            ArrayList<String> stringArrayList = getStringArrayList(values.optJSONArray(key));
            if (Intrinsics.areEqual(key, "exists")) {
                return data != null && data.containsKey(variable) == Boolean.parseBoolean(string);
            }
            if (data != null) {
                String lowerCase = variable.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                obj = data.get(lowerCase);
                if (obj == null) {
                    obj = data != null ? data.get(variable) : null;
                    if (obj == null) {
                        return false;
                    }
                }
            }
            switch (key.hashCode()) {
                case -1729128927:
                    if (!key.equals("i_not_contains")) {
                        break;
                    } else {
                        String lowerCase2 = obj.toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        String lowerCase3 = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (!StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) lowerCase3, false, 2, (Object) null)) {
                        }
                    }
                    break;
                case -1179774633:
                    if (!key.equals("is_any")) {
                    }
                    if (stringArrayList == null) {
                        break;
                    }
                    break;
                case -1039699439:
                    if (!key.equals("not_in")) {
                    }
                    if (stringArrayList == null) {
                        break;
                    }
                    break;
                case -969266188:
                    if (!key.equals("starts_with")) {
                    }
                    break;
                case -966353971:
                    if (!key.equals("regex_match")) {
                    }
                    break;
                case -665609109:
                    if (!key.equals("is_not_any")) {
                    }
                    if (stringArrayList == null) {
                    }
                    break;
                case -567445985:
                    if (!key.equals("contains")) {
                    }
                    break;
                case -327990090:
                    if (!key.equals("i_str_neq")) {
                        break;
                    } else {
                        String lowerCase4 = obj.toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        String lowerCase5 = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (!Intrinsics.areEqual(lowerCase4, lowerCase5)) {
                        }
                    }
                    break;
                case -159812115:
                    if (!key.equals("i_is_any")) {
                    }
                    if (stringArrayList == null) {
                        ArrayList<String> arrayList = stringArrayList;
                        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                            Iterator<T> it = arrayList.iterator();
                            while (it.hasNext()) {
                                String lowerCase6 = ((String) it.next()).toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                String lowerCase7 = obj.toString().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                if (Intrinsics.areEqual(lowerCase6, lowerCase7)) {
                                    break;
                                }
                            }
                        }
                        break;
                    }
                    break;
                case -92753547:
                    if (!key.equals("i_str_not_in")) {
                    }
                    if (stringArrayList == null) {
                        ArrayList<String> arrayList2 = stringArrayList;
                        if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                            Iterator<T> it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                String lowerCase8 = ((String) it2.next()).toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                String lowerCase9 = obj.toString().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                if (Intrinsics.areEqual(lowerCase8, lowerCase9)) {
                                    break;
                                }
                            }
                        }
                        break;
                    }
                    break;
                case 60:
                    if (!key.equals("<")) {
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string)) {
                    }
                    break;
                case 61:
                    if (!key.equals(f.b)) {
                    }
                    break;
                case 62:
                    if (!key.equals(">")) {
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string)) {
                    }
                    break;
                case 1084:
                    if (!key.equals("!=")) {
                    }
                    if (!Intrinsics.areEqual(obj.toString(), string)) {
                    }
                    break;
                case 1921:
                    if (!key.equals("<=")) {
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string)) {
                    }
                    break;
                case 1952:
                    if (!key.equals("==")) {
                    }
                    break;
                case 1983:
                    if (!key.equals(">=")) {
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string)) {
                    }
                    break;
                case 3244:
                    if (!key.equals("eq")) {
                    }
                    break;
                case 3294:
                    if (!key.equals(UserDataStore.GENDER)) {
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string)) {
                    }
                    break;
                case 3309:
                    if (!key.equals("gt")) {
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string)) {
                    }
                    break;
                case 3365:
                    if (!key.equals("in")) {
                    }
                    if (stringArrayList == null) {
                    }
                    break;
                case 3449:
                    if (!key.equals("le")) {
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string)) {
                    }
                    break;
                case 3464:
                    if (!key.equals("lt")) {
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string)) {
                    }
                    break;
                case 3511:
                    if (!key.equals("ne")) {
                    }
                    if (!Intrinsics.areEqual(obj.toString(), string)) {
                    }
                    break;
                case 102680:
                    if (!key.equals("gte")) {
                    }
                    if (Double.parseDouble(obj.toString()) >= Double.parseDouble(string)) {
                    }
                    break;
                case 107485:
                    if (!key.equals("lte")) {
                    }
                    if (Double.parseDouble(obj.toString()) <= Double.parseDouble(string)) {
                    }
                    break;
                case 108954:
                    if (!key.equals("neq")) {
                    }
                    if (!Intrinsics.areEqual(obj.toString(), string)) {
                    }
                    break;
                case 127966736:
                    if (key.equals("i_str_eq")) {
                        String lowerCase10 = obj.toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase10, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        String lowerCase11 = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase11, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    }
                    break;
                case 127966857:
                    if (!key.equals("i_str_in")) {
                    }
                    if (stringArrayList == null) {
                    }
                    break;
                case 363990325:
                    if (key.equals("i_contains")) {
                        String lowerCase12 = obj.toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase12, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        String lowerCase13 = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase13, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    }
                    break;
                case 1091487233:
                    if (!key.equals("i_is_not_any")) {
                    }
                    if (stringArrayList == null) {
                    }
                    break;
                case 1918401035:
                    if (key.equals("not_contains") && !StringsKt.contains$default((CharSequence) obj.toString(), (CharSequence) string, false, 2, (Object) null)) {
                    }
                    break;
                case 1961112862:
                    if (key.equals("i_starts_with")) {
                        String lowerCase14 = obj.toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase14, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        String lowerCase15 = string.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase15, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    }
                    break;
            }
            return false;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            return false;
        }
    }

    @JvmStatic
    public static final ArrayList<String> getStringArrayList(JSONArray jsonArray) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class) || jsonArray == null) {
            return null;
        }
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            int length = jsonArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jsonArray.get(i).toString());
            }
            return arrayList;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            return null;
        }
    }

    @JvmStatic
    public static final boolean isMatchCCRule(String ruleString, Bundle data) {
        if (!CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class) && ruleString != null && data != null) {
            try {
                JSONObject jSONObject = new JSONObject(ruleString);
                String key = getKey(jSONObject);
                if (key == null) {
                    return false;
                }
                Object obj = jSONObject.get(key);
                int iHashCode = key.hashCode();
                if (iHashCode != 3555) {
                    if (iHashCode != 96727) {
                        if (iHashCode == 109267 && key.equals("not")) {
                            return !isMatchCCRule(obj.toString(), data);
                        }
                    } else if (key.equals("and")) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (jSONArray == null) {
                            return false;
                        }
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (!isMatchCCRule(jSONArray.get(i).toString(), data)) {
                                return false;
                            }
                        }
                        return true;
                    }
                } else if (key.equals("or")) {
                    JSONArray jSONArray2 = (JSONArray) obj;
                    if (jSONArray2 == null) {
                        return false;
                    }
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (isMatchCCRule(jSONArray2.get(i2).toString(), data)) {
                            return true;
                        }
                    }
                    return false;
                }
                JSONObject jSONObject2 = (JSONObject) obj;
                if (jSONObject2 == null) {
                    return false;
                }
                return stringComparison(key, jSONObject2, data);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            }
        }
        return false;
    }

    @JvmStatic
    public static final String getMatchPropertyIDs(Bundle params) {
        String strOptString;
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return null;
        }
        try {
            JSONArray jSONArray = MACARules;
            if (jSONArray == null) {
                return "[]";
            }
            if (jSONArray != null && jSONArray.length() == 0) {
                return "[]";
            }
            JSONArray jSONArray2 = MACARules;
            Intrinsics.checkNotNull(jSONArray2, "null cannot be cast to non-null type org.json.JSONArray");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray2.length();
            for (int i = 0; i < length; i++) {
                String strOptString2 = jSONArray2.optString(i);
                if (strOptString2 != null) {
                    JSONObject jSONObject = new JSONObject(strOptString2);
                    long jOptLong = jSONObject.optLong("id");
                    if (jOptLong != 0 && (strOptString = jSONObject.optString("rule")) != null && isMatchCCRule(strOptString, params)) {
                        arrayList.add(Long.valueOf(jOptLong));
                    }
                }
            }
            String string = new JSONArray((Collection) arrayList).toString();
            Intrinsics.checkNotNullExpressionValue(string, "JSONArray(res).toString()");
            return string;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
            return null;
        }
    }

    @JvmStatic
    public static final void processParameters(Bundle params, String event) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            if (!enabled || params == null) {
                return;
            }
            try {
                generateInfo(params, event);
                params.putString("_audiencePropertyIds", getMatchPropertyIDs(params));
                params.putString("cs_maca", "1");
                removeGeneratedInfo(params);
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
        }
    }

    @JvmStatic
    public static final void generateInfo(Bundle params, String event) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(event, "event");
            params.putString("event", event);
            StringBuilder sb = new StringBuilder();
            Locale locale = Utility.INSTANCE.getLocale();
            String language = locale != null ? locale.getLanguage() : null;
            String str = "";
            if (language == null) {
                language = "";
            }
            StringBuilder sbAppend = sb.append(language).append('_');
            Locale locale2 = Utility.INSTANCE.getLocale();
            String country = locale2 != null ? locale2.getCountry() : null;
            if (country == null) {
                country = "";
            }
            params.putString("_locale", sbAppend.append(country).toString());
            String versionName = Utility.INSTANCE.getVersionName();
            if (versionName == null) {
                versionName = "";
            }
            params.putString("_appVersion", versionName);
            params.putString("_deviceOS", "ANDROID");
            params.putString("_platform", "mobile");
            String str2 = Build.MODEL;
            if (str2 == null) {
                str2 = "";
            }
            params.putString("_deviceModel", str2);
            params.putString("_nativeAppID", FacebookSdk.getApplicationId());
            String versionName2 = Utility.INSTANCE.getVersionName();
            if (versionName2 != null) {
                str = versionName2;
            }
            params.putString("_nativeAppShortVersion", str);
            params.putString("_timezone", Utility.INSTANCE.getDeviceTimeZoneName());
            params.putString("_carrier", Utility.INSTANCE.getCarrierName());
            params.putString("_deviceOSTypeName", "ANDROID");
            params.putString("_deviceOSVersion", Build.VERSION.RELEASE);
            params.putLong("_remainingDiskGB", Utility.INSTANCE.getAvailableExternalStorageGB());
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
        }
    }

    @JvmStatic
    public static final void removeGeneratedInfo(Bundle params) {
        if (CrashShieldHandler.isObjectCrashing(MACARuleMatchingManager.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(params, "params");
            for (String str : keys) {
                params.remove(str);
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, MACARuleMatchingManager.class);
        }
    }
}
