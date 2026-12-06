package com.inmobi.media;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: com.inmobi.media.bk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4362bk implements Interceptor {
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
    
        return r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d0 A[EDGE_INSN: B:156:0x01d0->B:123:0x01d0 BREAK  A[LOOP:0: B:25:0x006a->B:119:0x01c0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d0 A[EDGE_INSN: B:157:0x01d0->B:123:0x01d0 BREAK  A[LOOP:0: B:25:0x006a->B:119:0x01c0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0112  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        String str;
        long j;
        int i;
        String str2;
        String str3;
        Request request;
        Throwable th;
        Response response;
        int iCode;
        long jPow;
        Interceptor.Chain chain2 = chain;
        Intrinsics.checkNotNullParameter(chain2, "chain");
        Request request2 = chain2.request();
        Object objTag = request2.tag();
        C4391ck c4391ck = objTag instanceof C4391ck ? (C4391ck) objTag : null;
        String str4 = "Proxy configuration error";
        str = "";
        boolean z = true;
        if (c4391ck == null) {
            Intrinsics.checkNotNull(request2);
            try {
                Response responseProceed = chain2.proceed(request2);
                Intrinsics.checkNotNullExpressionValue(responseProceed, "proceed(...)");
                return responseProceed;
            } catch (IllegalArgumentException e) {
                String message = e.getMessage();
                if (!StringsKt.contains((CharSequence) (message != null ? message : ""), (CharSequence) "port out of range", true)) {
                    throw e;
                }
                Lazy lazy = Ba.f5784a;
                Ba.a(new C4570j3(e));
                throw new IOException("Proxy configuration error", e);
            } catch (NoSuchElementException e2) {
                Lazy lazy2 = Ba.f5784a;
                Ba.a(new C4570j3(e2));
                throw new IOException("Connection pool error", e2);
            }
        }
        int i2 = c4391ck.f6378a;
        int i3 = i2 + 1;
        Response responseProceed2 = null;
        int i4 = 0;
        Throwable e3 = null;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            if (responseProceed2 != null) {
                try {
                    try {
                        ResponseBody responseBodyBody = responseProceed2.body();
                        if (responseBodyBody != null) {
                            responseBodyBody.close();
                        }
                        responseProceed2 = chain2.proceed(request2);
                    } catch (IOException e4) {
                        e3 = e4;
                        str2 = str4;
                        str3 = str;
                        j = 0;
                        i = i3;
                        request = request2;
                        if (i4 != i2) {
                            long jPow2 = (long) (Math.pow(1.0d, i4) * c4391ck.b);
                            if (jPow2 > j) {
                                try {
                                    Thread.sleep(jPow2);
                                } catch (InterruptedException e5) {
                                    Thread.currentThread().interrupt();
                                    throw new IOException("Retry delay interrupted", e5);
                                }
                            } else {
                                continue;
                            }
                            i4++;
                            chain2 = chain;
                            request2 = request;
                            i3 = i;
                            str4 = str2;
                            str = str3;
                            z = true;
                        } else if (e3 == null) {
                        }
                    } catch (IllegalStateException e6) {
                        e3 = e6;
                        j = 0;
                        i = i3;
                        if (i4 == i2) {
                            request = request2;
                            str2 = str4;
                            str3 = str;
                            long jPow3 = (long) (Math.pow(1.0d, i4) * c4391ck.b);
                            if (jPow3 > j) {
                                try {
                                    Thread.sleep(jPow3);
                                } catch (InterruptedException e7) {
                                    Thread.currentThread().interrupt();
                                    throw new IOException("Retry delay interrupted", e7);
                                }
                            } else {
                                continue;
                            }
                            i4++;
                            chain2 = chain;
                            request2 = request;
                            i3 = i;
                            str4 = str2;
                            str = str3;
                            z = true;
                        } else if (e3 == null) {
                        }
                    } catch (NoSuchElementException e8) {
                        e3 = e8;
                        j = 0;
                        i = i3;
                        if (i4 == i2) {
                            Lazy lazy3 = Ba.f5784a;
                            Ba.a(new C4570j3(e3));
                            if (e3 == null) {
                            }
                        } else {
                            th = e3;
                            response = responseProceed2;
                            long jPow4 = (long) (Math.pow(1.0d, i4) * c4391ck.b);
                            if (jPow4 > j) {
                                try {
                                    Thread.sleep(jPow4);
                                } catch (InterruptedException e9) {
                                    Thread.currentThread().interrupt();
                                    throw new IOException("Retry delay interrupted", e9);
                                }
                            }
                            request = request2;
                            str3 = str;
                            e3 = th;
                            responseProceed2 = response;
                            str2 = str4;
                            i4++;
                            chain2 = chain;
                            request2 = request;
                            i3 = i;
                            str4 = str2;
                            str = str3;
                            z = true;
                        }
                    }
                    try {
                        Intrinsics.checkNotNull(responseProceed2);
                        j = 0;
                        try {
                            Intrinsics.checkNotNullParameter(responseProceed2, "<this>");
                            iCode = responseProceed2.code();
                        } catch (IOException e10) {
                            e3 = e10;
                            i = i3;
                            request = request2;
                            str3 = str;
                            str2 = str4;
                            if (i4 != i2) {
                            }
                        } catch (IllegalStateException e11) {
                            e3 = e11;
                            i = i3;
                        } catch (NoSuchElementException e12) {
                            e3 = e12;
                            i = i3;
                        }
                    } catch (IOException e13) {
                        e3 = e13;
                        j = 0;
                        i = i3;
                    } catch (IllegalStateException e14) {
                        e3 = e14;
                        j = 0;
                        i = i3;
                    } catch (NoSuchElementException e15) {
                        e3 = e15;
                        j = 0;
                        i = i3;
                        if (i4 == i2) {
                        }
                    }
                    if (400 <= iCode || iCode >= 600 || !AbstractC4897uh.a(responseProceed2) || i4 >= i2) {
                        break;
                        break;
                    }
                    th = e3;
                    i = i3;
                    response = responseProceed2;
                    try {
                        jPow = (long) (Math.pow(1.0d, i4) * c4391ck.b);
                        if (jPow > 0) {
                            try {
                                Thread.sleep(jPow);
                            } catch (InterruptedException e16) {
                                Thread.currentThread().interrupt();
                                throw new IOException("Retry delay interrupted", e16);
                            }
                        }
                    } catch (IOException e17) {
                        e3 = e17;
                        request = request2;
                        str3 = str;
                        responseProceed2 = response;
                        str2 = str4;
                        if (i4 != i2) {
                        }
                    } catch (IllegalStateException e18) {
                        e3 = e18;
                        responseProceed2 = response;
                        if (i4 == i2) {
                        }
                    } catch (NoSuchElementException e19) {
                        e3 = e19;
                        responseProceed2 = response;
                        if (i4 == i2) {
                        }
                    }
                    request = request2;
                    str3 = str;
                    e3 = th;
                    responseProceed2 = response;
                    str2 = str4;
                } catch (IllegalArgumentException e20) {
                    String message2 = e20.getMessage();
                    if (message2 != null) {
                        str = message2;
                    }
                    if (!StringsKt.contains((CharSequence) str, (CharSequence) "port out of range", true)) {
                        throw e20;
                    }
                    Lazy lazy4 = Ba.f5784a;
                    Ba.a(new C4570j3(e20));
                    throw new IOException(str4, e20);
                } catch (CancellationException e21) {
                    throw e21;
                }
            } else {
                responseProceed2 = chain2.proceed(request2);
                Intrinsics.checkNotNull(responseProceed2);
                j = 0;
                Intrinsics.checkNotNullParameter(responseProceed2, "<this>");
                iCode = responseProceed2.code();
                if (400 <= iCode) {
                    break;
                }
                th = e3;
                i = i3;
                response = responseProceed2;
                jPow = (long) (Math.pow(1.0d, i4) * c4391ck.b);
                if (jPow > 0) {
                }
                request = request2;
                str3 = str;
                e3 = th;
                responseProceed2 = response;
                str2 = str4;
            }
            i4++;
            chain2 = chain;
            request2 = request;
            i3 = i;
            str4 = str2;
            str = str3;
            z = true;
        }
        if (e3 == null) {
            throw new IOException("Retry policy exhausted", e3);
        }
        if (responseProceed2 != null) {
            return responseProceed2;
        }
        throw new IOException("Retry policy exhausted");
    }
}
