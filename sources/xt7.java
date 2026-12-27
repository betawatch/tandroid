// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xt7 extends FutureTask {
    public final /* synthetic */ oz a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt7(oz ozVar, wt7 wt7Var) {
        super(wt7Var);
        this.a = ozVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        oz ozVar = this.a;
        AtomicBoolean atomicBoolean = ozVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            ozVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            ozVar.b(null);
        } catch (ExecutionException e2) {
            mvd.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            mvd.h("An error occurred while executing doInBackground()", th);
        }
    }
}
