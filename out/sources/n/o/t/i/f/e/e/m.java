package n.o.t.i.f.e.e;

import app.notifee.core.interfaces.MethodCallResult;
import com.google.common.util.concurrent.FutureCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class m implements FutureCallback<List<u>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodCallResult f11315a;

    public m(MethodCallResult methodCallResult) {
        this.f11315a = methodCallResult;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onFailure(Throwable th) {
        this.f11315a.onComplete(new Exception(th), null);
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public void onSuccess(List<u> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<u> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f11320a);
        }
        this.f11315a.onComplete(null, arrayList);
    }
}
