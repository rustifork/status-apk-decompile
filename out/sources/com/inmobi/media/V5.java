package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class V5 implements T5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile CrashConfig f6223a;
    public final C4974xd b;
    public final List c;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public V5(Context context, CrashConfig crashConfig, C4974xd eventBus) {
        V5 v5;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(crashConfig, "crashConfig");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.f6223a = crashConfig;
        this.b = eventBus;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        this.c = listSynchronizedList;
        if (this.f6223a.getCrashConfig().getEnabled()) {
            listSynchronizedList.add(new C4856t5(Thread.getDefaultUncaughtExceptionHandler(), this));
        }
        if (this.f6223a.getAnr().getAppExitReason().getEnabled()) {
            Y5.f6284a.getClass();
            if (Y5.t()) {
                v5 = this;
                listSynchronizedList.add(new S1(context, v5, this.f6223a.getAnr().getAppExitReason().getIncidentWaitInterval(), this.f6223a.getAnr().getAppExitReason().getMaxNumberOfLines()));
            } else {
                v5 = this;
            }
        }
        if (v5.f6223a.getAnr().getWatchdog().getEnabled()) {
            listSynchronizedList.add(new C4370c(v5.f6223a.getAnr().getWatchdog().getInterval(), this));
        }
    }

    public final void a(Ca incidentEvent) {
        int i;
        Intrinsics.checkNotNullParameter(incidentEvent, "incidentEvent");
        if ((incidentEvent instanceof T1) && this.f6223a.getAnr().getAppExitReason().getEnabled()) {
            i = 152;
        } else if ((incidentEvent instanceof C4884u5) && this.f6223a.getCrashConfig().getEnabled()) {
            i = 150;
        } else if (!(incidentEvent instanceof C4652lq) || !this.f6223a.getAnr().getWatchdog().getEnabled()) {
            return;
        } else {
            i = 151;
        }
        this.b.b(new C4458f3(i, incidentEvent.f5858a, MapsKt.mapOf(TuplesKt.to("data", incidentEvent))));
    }
}
