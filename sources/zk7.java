// default package

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
