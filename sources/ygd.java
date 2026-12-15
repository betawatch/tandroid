// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ygd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public ygd(dhd dhdVar, ap apVar, boolean z) {
        this.a = new WeakReference(dhdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        dhd dhdVar = (dhd) this.a.get();
        if (dhdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = dhdVar.b;
        n7f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == dhdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (dhdVar.i(0)) {
                if (!mv2Var.c()) {
                    dhdVar.d(mv2Var, this.b, this.c);
                }
                if (dhdVar.j()) {
                    dhdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
