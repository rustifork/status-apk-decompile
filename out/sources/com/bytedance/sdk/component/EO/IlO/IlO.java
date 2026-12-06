package com.bytedance.sdk.component.EO.IlO;

import android.os.SystemClock;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes9.dex */
public class IlO {
    long Bc;
    long Cc;
    long EO;
    long IlO = SystemClock.elapsedRealtime();
    long MY;
    long lEW;
    long tV;
    long vCE;

    public void IlO() {
        this.EO = SystemClock.elapsedRealtime();
    }

    public void MY() {
        this.tV = SystemClock.elapsedRealtime();
    }

    public void EO() {
        this.Cc = SystemClock.elapsedRealtime();
    }

    public long tV() {
        return this.IlO;
    }

    public void Cc() {
        this.vCE = SystemClock.elapsedRealtime();
    }

    public long vCE() {
        return this.vCE;
    }

    public long Bc() {
        return this.EO;
    }

    public long lEW() {
        return this.tV;
    }

    public long DmF() {
        return this.Cc;
    }

    public long NV() {
        return this.Bc;
    }

    public void EV() {
        this.Bc = SystemClock.elapsedRealtime();
    }

    public long rp() {
        return this.lEW;
    }

    public void hp() {
        this.lEW = SystemClock.elapsedRealtime();
    }

    public long bWL() {
        return this.MY;
    }

    public void ea() {
        this.MY = SystemClock.elapsedRealtime();
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.IlO + ", asyncCallExecTs=" + this.MY + ", requestStartExecTs=" + this.EO + ", requestConnectStartTs=" + this.tV + ", requestConnectFinishTs=" + this.Cc + ", reqCallServerStartTs=" + this.Bc + ", reqCallServerFinishTs=" + this.lEW + AbstractJsonLexerKt.END_OBJ;
    }
}
