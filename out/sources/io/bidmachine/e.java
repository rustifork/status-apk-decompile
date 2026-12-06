package io.bidmachine;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import io.bidmachine.internal.InterfaceC6221p;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f10582a = new AtomicBoolean(false);
    private volatile String b;

    class a implements OnSuccessListener {
        a() {
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(AppSetIdInfo appSetIdInfo) {
            if (appSetIdInfo.getScope() == 2) {
                e.this.b = appSetIdInfo.getId();
            }
        }
    }

    e() {
    }

    public void b(final Context context) {
        if (this.f10582a.compareAndSet(false, true)) {
            p.a().execute(new InterfaceC6221p() { // from class: io.bidmachine.e$$ExternalSyntheticLambda0
                @Override // io.bidmachine.utils.SafeRunnable
                public final void onRun() {
                    this.f$0.a(context);
                }
            });
        }
    }

    public String a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(new a());
    }
}
