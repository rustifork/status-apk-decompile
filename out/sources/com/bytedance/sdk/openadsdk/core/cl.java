package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes9.dex */
public class cl {
    private static int EO = -1;
    private static volatile Context IlO;
    private static volatile xF<com.bytedance.sdk.openadsdk.tV.IlO> MY;

    public static Context IlO() {
        if (IlO == null) {
            MY(null);
        }
        return IlO;
    }

    public static Context IlO(Context context) {
        if (context == null) {
            context = IlO();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public static void MY(Context context) {
        if (IlO == null) {
            synchronized (cl.class) {
                if (IlO == null) {
                    if (context != null) {
                        IlO = context;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            IlO = applicationContext;
                        }
                        return;
                    }
                    try {
                        Application applicationIlO = IlO.IlO();
                        if (applicationIlO != null) {
                            IlO = applicationIlO;
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public static int MY() {
        Context contextIlO;
        if (EO < 0 && (contextIlO = IlO()) != null) {
            EO = ViewConfiguration.get(contextIlO).getScaledTouchSlop();
        }
        return EO;
    }

    public static xF<com.bytedance.sdk.openadsdk.tV.IlO> EO() {
        if (MY == null) {
            synchronized (cl.class) {
                if (MY == null) {
                    MY = new AXM(IlO);
                }
            }
        }
        return MY;
    }

    public static com.bytedance.sdk.openadsdk.core.settings.vCE tV() {
        return com.bytedance.sdk.openadsdk.core.settings.hp.aP();
    }

    public static com.bytedance.sdk.openadsdk.ea.EO.MY Cc() {
        if (!com.bytedance.sdk.openadsdk.core.settings.DmF.IlO()) {
            return com.bytedance.sdk.openadsdk.ea.EO.EO.IlO();
        }
        return com.bytedance.sdk.openadsdk.tV.IlO.tV.IlO();
    }

    private static class IlO {
        private static volatile Application IlO;

        public static Application IlO() {
            return IlO;
        }

        static {
            try {
                Object objMY = MY();
                IlO = (Application) objMY.getClass().getMethod("getApplication", new Class[0]).invoke(objMY, new Object[0]);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.IlO("MyApplication", "application get failed", th);
            }
        }

        private static Object MY() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                return method.invoke(null, new Object[0]);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.oeT.IlO("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }
    }
}
