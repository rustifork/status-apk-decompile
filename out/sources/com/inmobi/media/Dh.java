package com.inmobi.media;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes13.dex */
public final class Dh extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5826a;
    public final /* synthetic */ Vg b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Ref.BooleanRef d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dh(Vg vg, int i, Ref.BooleanRef booleanRef, Continuation continuation) {
        super(2, continuation);
        this.b = vg;
        this.c = i;
        this.d = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Dh dh = new Dh(this.b, this.c, this.d, continuation);
        dh.f5826a = obj;
        return dh;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Dh) create((S9) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SQLiteStatement sQLiteStatementCompileStatement;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        SQLiteDatabase sQLiteDatabase = ((S9) this.f5826a).c;
        if (sQLiteDatabase == null || (sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO pings (id, url, headers, allow_redirects, priority, ack_required, time_created, owner, retry_count, retryAfter, telemetry_metadata, status) SELECT ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? WHERE (SELECT COUNT(*) FROM pings) < ?")) == null) {
            return Unit.INSTANCE;
        }
        Vg vg = this.b;
        int i = this.c;
        Ref.BooleanRef booleanRef = this.d;
        try {
            ContentValues contentValuesA = Hh.a(vg);
            boolean z = true;
            sQLiteStatementCompileStatement.bindString(1, contentValuesA.getAsString("id"));
            sQLiteStatementCompileStatement.bindString(2, contentValuesA.getAsString("url"));
            sQLiteStatementCompileStatement.bindString(3, contentValuesA.getAsString("headers"));
            sQLiteStatementCompileStatement.bindString(4, contentValuesA.getAsString("allow_redirects"));
            sQLiteStatementCompileStatement.bindString(5, contentValuesA.getAsString(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY));
            sQLiteStatementCompileStatement.bindString(6, contentValuesA.getAsString("ack_required"));
            Long asLong = contentValuesA.getAsLong("time_created");
            Intrinsics.checkNotNullExpressionValue(asLong, "getAsLong(...)");
            sQLiteStatementCompileStatement.bindLong(7, asLong.longValue());
            sQLiteStatementCompileStatement.bindString(8, contentValuesA.getAsString("owner"));
            Long asLong2 = contentValuesA.getAsLong("retry_count");
            Intrinsics.checkNotNullExpressionValue(asLong2, "getAsLong(...)");
            sQLiteStatementCompileStatement.bindLong(9, asLong2.longValue());
            Long asLong3 = contentValuesA.getAsLong("retryAfter");
            Intrinsics.checkNotNullExpressionValue(asLong3, "getAsLong(...)");
            sQLiteStatementCompileStatement.bindLong(10, asLong3.longValue());
            String asString = contentValuesA.getAsString("telemetry_metadata");
            if (asString != null) {
                sQLiteStatementCompileStatement.bindString(11, asString);
            } else {
                sQLiteStatementCompileStatement.bindNull(11);
            }
            sQLiteStatementCompileStatement.bindString(12, contentValuesA.getAsString("status"));
            sQLiteStatementCompileStatement.bindLong(13, i);
            if (sQLiteStatementCompileStatement.executeInsert() == -1) {
                z = false;
            }
            booleanRef.element = z;
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(sQLiteStatementCompileStatement, null);
            return unit;
        } finally {
        }
    }
}
