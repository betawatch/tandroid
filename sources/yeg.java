// default package

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yeg implements zh0 {
    public final WeakReference a;
    public final op b;
    public final boolean c;

    public yeg(dfg dfgVar, op opVar, boolean z) {
        this.a = new WeakReference(dfgVar);
        this.b = opVar;
        this.c = z;
    }

    @Override // zh0
    public final void a(gt2 gt2Var) {
        dfg dfgVar = (dfg) this.a.get();
        if (dfgVar == null) {
            return;
        }
        ReentrantLock reentrantLock = dfgVar.b;
        z6i.j("onReportServiceBinding must be called on the GoogleApiClient handler thread", Looper.myLooper() == dfgVar.a.o.h);
        reentrantLock.lock();
        try {
            if (dfgVar.i(0)) {
                if (!gt2Var.d()) {
                    dfgVar.c(gt2Var, this.b, this.c);
                }
                if (dfgVar.j()) {
                    dfgVar.a();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
