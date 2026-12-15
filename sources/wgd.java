// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class wgd implements ph0 {
    public final WeakReference a;
    public final ap b;
    public final boolean c;

    public wgd(bhd bhdVar, ap apVar, boolean z) {
        this.a = new WeakReference(bhdVar);
        this.b = apVar;
        this.c = z;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        bhd bhdVar = (bhd) this.a.get();
        if (bhdVar == null) {
            return;
        }
        ReentrantLock reentrantLock = bhdVar.b;
        l7f.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == bhdVar.a.o.h);
        reentrantLock.lock();
        try {
            if (bhdVar.i(0)) {
                if (!mv2Var.c()) {
                    bhdVar.d(mv2Var, this.b, this.c);
                }
                if (bhdVar.j()) {
                    bhdVar.b();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
