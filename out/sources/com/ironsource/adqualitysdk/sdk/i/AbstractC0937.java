package com.ironsource.adqualitysdk.sdk.i;

import android.media.MediaPlayer;
import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᖨ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0937 {

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static Field f2572;

    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    public static Field f2573;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    public static Field f2574;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static Field f2575;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static Object f2576;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static Class f2577;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String f2589 = StringFog.decrypt("W0OgfJHmPC5uRKh9\n", "Gi3EDv6PWHs=\n");

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String f2588 = StringFog.decrypt("GtvBrygv3dM7/dyYISjbyg==\n", "d5Sv7ERGvrg=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String f2587 = StringFog.decrypt("JLUI8+zUQesFkxXT5s9H8Q==\n", "Sfpmp4OhIoM=\n");

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f2586 = StringFog.decrypt("1wPzwBiv\n", "ulWapW/ccU4=\n");

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f2585 = StringFog.decrypt("lOO+7hYcX/eL5rn7DQ==\n", "+a/XnWJ5MZI=\n");

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final String f2584 = StringFog.decrypt("XOQ9SylwkmpV4iw=\n", "O4FJAkcD5gs=\n");

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f2583 = StringFog.decrypt("rCow+IGeMy2nOw==\n", "y09EvOT4Ulg=\n");

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static final String f2582 = StringFog.decrypt("HrjmtsAnGVkahPyawCQE\n", "c/eI/65BdhU=\n");

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public static final String f2581 = StringFog.decrypt("RgugAyBQwyhOMKcvIXHaN18hoCU9\n", "K0TOQE89s0Q=\n");

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public static final String f2580 = StringFog.decrypt("XkOvJHRnDp5BaaU4b3EKml1psw==\n", "MwzBdAYCfv8=\n");

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static final String f2579 = StringFog.decrypt("0Zpj2lAM7m/TuH3lUB3gYNWmeexbDPc=\n", "vNUNiTVphSw=\n");

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static final String f2578 = StringFog.decrypt("or64TdKV19Ouirhb\n", "z/PdKbv0h78=\n");

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static View.OnTouchListener m11098(View view) {
        try {
            Object objM11100 = m11100(view);
            if (objM11100 == null) {
                return null;
            }
            Class<?> cls = objM11100.getClass();
            synchronized (AbstractC0401.class) {
                if (f2572 == null) {
                    f2572 = m11101(cls, f2587);
                }
            }
            return (View.OnTouchListener) f2572.get(objM11100);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static View.OnClickListener m11099(View view) {
        try {
            Object objM11100 = m11100(view);
            if (objM11100 == null) {
                return null;
            }
            Class<?> cls = objM11100.getClass();
            synchronized (AbstractC0401.class) {
                if (f2573 == null) {
                    f2573 = m11101(cls, f2588);
                }
            }
            return (View.OnClickListener) f2573.get(objM11100);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static ArrayList m11102() {
        try {
            if (f2577 == null || f2576 == null) {
                Class<?> cls = Class.forName(StringFog.decrypt("FdHfXmy3f+cC1t5bLYlypxDQzGFisHquEc38QGy8eqU=\n", "dL+7LAPeG8k=\n"));
                f2577 = cls;
                f2576 = cls.getMethod(f2584, null).invoke(null, null);
            }
            Class cls2 = f2577;
            Object obj = f2576;
            if (f2575 == null) {
                Field declaredField = cls2.getDeclaredField(f2586);
                f2575 = declaredField;
                declaredField.setAccessible(true);
            }
            Object obj2 = f2575.get(obj);
            if (obj2 instanceof List) {
                return new ArrayList((List) obj2);
            }
            if (obj2 instanceof View[]) {
                return new ArrayList(Arrays.asList((View[]) obj2));
            }
            return new ArrayList();
        } catch (Throwable th) {
            AbstractC0522.m10902(f2589, StringFog.decrypt("EmrO0qpr5ZYjbNXTv2vVmjl808qVKuySMH3Ona4i54QkIpw=\n", "Vxi8vdhLgvM=\n") + th.getLocalizedMessage());
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11103(MediaPlayer mediaPlayer, InterfaceC0385 interfaceC0385) {
        try {
            Field fieldM11101 = m11101(MediaPlayer.class, f2582);
            MediaPlayer.OnInfoListener onInfoListener = (MediaPlayer.OnInfoListener) fieldM11101.get(mediaPlayer);
            if (onInfoListener instanceof C0383) {
                return;
            }
            fieldM11101.set(mediaPlayer, new C0383(onInfoListener, interfaceC0385));
        } catch (Exception e) {
            AbstractC1303.m11318(f2589, StringFog.decrypt("wOnC+rY0NviF6dXlqHU88+r1/fCgfT7fy/3f2a1nK/PL/sI=\n", "pZuwlcQUX5Y=\n"), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11104(MediaPlayer mediaPlayer, InterfaceC0396 interfaceC0396) {
        try {
            Field fieldM11101 = m11101(MediaPlayer.class, f2581);
            MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) fieldM11101.get(mediaPlayer);
            if (onCompletionListener instanceof C0394) {
                return;
            }
            fieldM11101.set(mediaPlayer, new C0394(onCompletionListener, interfaceC0396));
        } catch (Exception e) {
            AbstractC1303.m11318(f2589, StringFog.decrypt("vkAkZWE6OeH7QDN6f3sz6pRcG293czHMtF8mZnZuOeC1fj95Z38+6qk=\n", "2zJWChMaUI8=\n"), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11106(MediaPlayer mediaPlayer, InterfaceC1310 interfaceC1310) {
        try {
            Field fieldM11101 = m11101(MediaPlayer.class, f2580);
            MediaPlayer.OnPreparedListener onPreparedListener = (MediaPlayer.OnPreparedListener) fieldM11101.get(mediaPlayer);
            if (onPreparedListener instanceof C1287) {
                return;
            }
            fieldM11101.set(mediaPlayer, new C1287(onPreparedListener, interfaceC1310));
        } catch (Exception e) {
            AbstractC1303.m11318(f2589, StringFog.decrypt("BolhMappf5xDiXYutCh1lyyVXju8IHeiEZ5jP6oscr4KiGc7tixk\n", "Y/sTXthJFvI=\n"), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m11105(MediaPlayer mediaPlayer, InterfaceC1267 interfaceC1267) {
        try {
            Field fieldM11101 = m11101(MediaPlayer.class, f2579);
            MediaPlayer.OnSeekCompleteListener onSeekCompleteListener = (MediaPlayer.OnSeekCompleteListener) fieldM11101.get(mediaPlayer);
            if (onSeekCompleteListener instanceof C1261) {
                return;
            }
            fieldM11101.set(mediaPlayer, new C1261(onSeekCompleteListener, interfaceC1267));
        } catch (Exception e) {
            AbstractC1303.m11318(f2589, StringFog.decrypt("0AkniLQS0AqVCTCXqlPaAfoVBoKjWfoL2As5grJX9Q3GDzCJo0A=\n", "tXtV58YyuWQ=\n"), (Throwable) e, false);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Object m11100(View view) {
        try {
            synchronized (AbstractC0401.class) {
                if (f2574 == null) {
                    f2574 = m11101(View.class, f2585);
                }
            }
            return f2574.get(view);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Field m11101(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            AbstractC1303.m11318(f2589, StringFog.decrypt("NC0flEjvoSpxOAiPfqqrKDAtCJ98pq0oNQ==\n", "UV9t+zrPyEQ=\n"), (Throwable) e, false);
            return null;
        }
    }
}
