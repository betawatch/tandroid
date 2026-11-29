// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yi7 extends FutureTask {
    public final /* synthetic */ oy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi7(oy oyVar, xi7 xi7Var) {
        super(xi7Var);
        this.a = oyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        oy oyVar = this.a;
        AtomicBoolean atomicBoolean = oyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            oyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            oyVar.b(null);
        } catch (ExecutionException e2) {
            okb.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            okb.h("An error occurred while executing doInBackground()", th);
        }
    }
}
