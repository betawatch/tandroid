// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wm7 extends FutureTask {
    public final /* synthetic */ ly a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm7(ly lyVar, vm7 vm7Var) {
        super(vm7Var);
        this.a = lyVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        ly lyVar = this.a;
        AtomicBoolean atomicBoolean = lyVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            lyVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            lyVar.b(null);
        } catch (ExecutionException e2) {
            ffc.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            ffc.g("An error occurred while executing doInBackground()", th);
        }
    }
}
