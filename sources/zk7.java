// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zk7 extends FutureTask {
    public final /* synthetic */ zx a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk7(zx zxVar, yk7 yk7Var) {
        super(yk7Var);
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
            rkc.f("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            rkc.f("An error occurred while executing doInBackground()", th);
        }
    }
}
