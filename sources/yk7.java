// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yk7 extends FutureTask {
    public final /* synthetic */ zx a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk7(zx zxVar, xk7 xk7Var) {
        super(xk7Var);
        this.a = zxVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        zx zxVar = this.a;
        AtomicBoolean atomicBoolean = zxVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            zxVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            zxVar.b(null);
        } catch (ExecutionException e2) {
            qkc.f("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            qkc.f("An error occurred while executing doInBackground()", th);
        }
    }
}
