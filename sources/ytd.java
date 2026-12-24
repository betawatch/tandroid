// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ytd implements bj0 {
    public final WeakReference a;
    public final bq b;
    public final boolean c;

    public ytd(dud dudVar, bq bqVar, boolean z) {
        this.a = new WeakReference(dudVar);
        this.b = bqVar;
        this.c = z;
    }

    @Override // bj0
    public final void a(vx2 vx2Var) {
        dud dudVar = (dud) this.a.get();
        if (dudVar == null) {
            return;
        }
        ReentrantLock reentrantLock = dudVar.b;
        zkf.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == dudVar.a.o.h);
        reentrantLock.lock();
        try {
            if (dudVar.j(0)) {
                if (!vx2Var.d()) {
                    dudVar.f(vx2Var, this.b, this.c);
                }
                if (dudVar.k()) {
                    dudVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
