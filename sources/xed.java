// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xed implements n55, o55 {
    public final /* synthetic */ yed a;

    public /* synthetic */ xed(yed yedVar) {
        this.a = yedVar;
    }

    @Override // n55
    public final void onConnected(Bundle bundle) {
        yed yedVar = this.a;
        f5f.h(yedVar.I);
        wsa wsaVar = yedVar.w;
        f5f.h(wsaVar);
        wsaVar.B(new wed(yedVar));
    }

    @Override // o55
    public final void onConnectionFailed(av2 av2Var) {
        yed yedVar = this.a;
        ReentrantLock reentrantLock = yedVar.b;
        reentrantLock.lock();
        try {
            if (yedVar.x && !av2Var.b()) {
                yedVar.f();
                yedVar.b();
            } else {
                yedVar.g(av2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // n55
    public final void onConnectionSuspended(int i) {
    }
}
