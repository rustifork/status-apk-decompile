package io.bidmachine.iab.mraid;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public class MraidUtils {
    public static final String ARG_OPEN_PRIVACY_SHEET_DATA = "data";
    public static final String COMMAND_URL_PREFIX = "mraid://";
    public static final int DEFAULT_CLOSE_TIME_SEC = 3;
    static String d;
    public static String dynamicMraidJs;
    public static final long MAX_ON_SCREEN_TIME_MS = TimeUnit.SECONDS.toMillis(30);
    public static final String COMMAND_OPEN_PRIVACY_SHEET = "openPrivacySheet";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f10619a = Arrays.asList("close", n.e, "open", "playVideo", n.g, n.h, "setResizeProperties", "useCustomClose", "noFill", "loaded", "AdStarted", "AdStopped", "AdSkipped", "AdSkippableStateChange", "AdVideoStart", "AdVideoFirstQuartile", "AdVideoMidpoint", "AdVideoThirdQuartile", "AdVideoComplete", "AdUserClose", "AdPaused", "AdPlaying", "AdClickThru", "AdLog", "AdError", "createCalendarEvent", "storePicture", COMMAND_OPEN_PRIVACY_SHEET);
    private static final char[] b = {'\"', '\''};
    private static final MraidJsValidator c = new b();

    private static class b implements MraidJsValidator {
        private b() {
        }

        @Override // io.bidmachine.iab.mraid.MraidJsValidator
        public boolean checkParamsForCommand(String str, Map map) {
            return MraidUtils.b(str, map);
        }

        @Override // io.bidmachine.iab.mraid.MraidJsValidator
        public boolean isValidCommand(String str) {
            return MraidUtils.b(str);
        }

        @Override // io.bidmachine.iab.mraid.MraidJsValidator
        public String removePrefix(String str) {
            return str.substring(8);
        }
    }

    static String b() {
        String str = dynamicMraidJs;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (d == null) {
            d = new String(Base64.decode(MraidJs.JS, 0)).replace("%%VERSION%%", "");
        }
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String c(String str) {
        return str;
    }

    public static View getRootViewFromActivity(final Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getWindow().getDecorView().findViewById(R.id.content);
        }
        return null;
    }

    public static View getRootViewFromView(final View view) {
        View rootView;
        if (view == null || (rootView = view.getRootView()) == null) {
            return null;
        }
        View viewFindViewById = rootView.findViewById(R.id.content);
        return viewFindViewById != null ? viewFindViewById : rootView;
    }

    public static View getTopmostView(final Context context, final View view) {
        View rootViewFromActivity = getRootViewFromActivity(context);
        return rootViewFromActivity != null ? rootViewFromActivity : getRootViewFromView(view);
    }

    public static View obtainRootView(Context context, View view) {
        View topmostView = getTopmostView(context, view);
        return topmostView instanceof ViewGroup ? (ViewGroup) topmostView : view;
    }

    public static Map<String, String> parseCommandUrl(String commandUrl) {
        return parseCommandUrl(commandUrl, c);
    }

    public static String processRawHtml(String rawHtml) {
        StringBuffer stringBuffer = new StringBuffer(rawHtml);
        List listA = a(rawHtml, b);
        boolean zB = b(rawHtml, "html", listA);
        boolean zB2 = b(rawHtml, "head", listA);
        boolean zB3 = b(rawHtml, "body", listA);
        if ((!zB && (zB2 || zB3)) || (zB && !zB3)) {
            return rawHtml;
        }
        if (!zB) {
            stringBuffer.insert(0, "<html><head></head><body><div align=\"center\">");
            stringBuffer.append("</div></body></html>");
        } else if (!zB2) {
            Matcher matcher = Pattern.compile("<html[^>]*>", 2).matcher(stringBuffer);
            for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
                stringBuffer.insert(matcher.end(), "<head></head>");
            }
        }
        a(stringBuffer);
        return stringBuffer.toString();
    }

    public static Map<String, String> parseCommandUrl(final String commandUrl, MraidJsValidator validator) {
        MraidLog.d("parseCommandUrl", new Function0() { // from class: io.bidmachine.iab.mraid.MraidUtils$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MraidUtils.c(commandUrl);
            }
        });
        String strRemovePrefix = validator.removePrefix(commandUrl);
        HashMap map = new HashMap();
        int iIndexOf = strRemovePrefix.indexOf(63);
        if (iIndexOf != -1) {
            String strSubstring = strRemovePrefix.substring(0, iIndexOf);
            for (String str : strRemovePrefix.substring(iIndexOf + 1).split("&")) {
                int iIndexOf2 = str.indexOf(61);
                map.put(str.substring(0, iIndexOf2), str.substring(iIndexOf2 + 1));
            }
            strRemovePrefix = strSubstring;
        }
        if (!validator.isValidCommand(strRemovePrefix)) {
            MraidLog.w("command", "%s is unknown", strRemovePrefix);
            return null;
        }
        if (!validator.checkParamsForCommand(strRemovePrefix, map)) {
            MraidLog.w("command", "URL %s is missing parameters", commandUrl);
            return null;
        }
        HashMap map2 = new HashMap();
        map2.put("command", strRemovePrefix);
        map2.putAll(map);
        return map2;
    }

    static int a(String str, String str2, List list) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (list == null) {
                list = a(str, b);
            }
            Matcher matcher = Pattern.compile(String.format("<%s[^>]*>", str2), 2).matcher(str);
            while (matcher.find()) {
                int iEnd = matcher.end();
                if (a(iEnd, list)) {
                    return iEnd;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str) {
        return f10619a.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str, Map map) {
        str.hashCode();
        str.hashCode();
        switch (str) {
            case "playVideo":
            case "open":
            case "storePicture":
                return map.containsKey("url");
            case "openPrivacySheet":
                return map.containsKey("data");
            case "createCalendarEvent":
                return map.containsKey("eventJSON");
            case "setOrientationProperties":
                return map.containsKey("allowOrientationChange") && map.containsKey("forceOrientation");
            case "setResizeProperties":
                return map.containsKey("width") && map.containsKey("height") && map.containsKey("offsetX") && map.containsKey("offsetY") && map.containsKey("customClosePosition") && map.containsKey("allowOffscreen");
            case "useCustomClose":
                return map.containsKey("useCustomClose");
            default:
                return true;
        }
    }

    static void a(StringBuffer stringBuffer) {
        int iA;
        if (!TextUtils.isEmpty(stringBuffer) && (iA = a(stringBuffer.toString(), "head", null)) > -1) {
            stringBuffer.insert(iA, a());
        }
    }

    static List a(String str, char... cArr) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str) && cArr != null) {
            try {
                int[] iArr = new int[cArr.length];
                Arrays.fill(iArr, -1);
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    int i2 = 0;
                    while (true) {
                        if (i2 >= cArr.length) {
                            break;
                        }
                        if (cCharAt == cArr[i2]) {
                            int i3 = iArr[i2];
                            if (i3 > -1) {
                                arrayList.add(new Pair(Integer.valueOf(i3), Integer.valueOf(i)));
                                iArr[i2] = -1;
                            } else {
                                iArr[i2] = i;
                            }
                        } else {
                            i2++;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }

    private static boolean a(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            if (i >= ((Integer) pair.first).intValue() && i <= ((Integer) pair.second).intValue()) {
                return false;
            }
        }
        return true;
    }

    static String a() {
        return "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=1.0, user-scalable=no\" /><style>body { margin:0; padding:0;}*:not(input) { -webkit-touch-callout:none; -webkit-user-select:none; -webkit-text-size-adjust:none; -webkit-tap-highlight-color: rgba(0, 0, 0, 0); }</style>";
    }

    private static boolean b(String str, String str2, List list) {
        return a(str, str2, list) > -1;
    }
}
