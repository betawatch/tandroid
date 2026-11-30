// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w8d implements h15, i15 {
    public final /* synthetic */ x8d a;

    public /* synthetic */ w8d(x8d x8dVar) {
        this.a = x8dVar;
    }

    @Override // h15
    public final void onConnected(Bundle bundle) {
        x8d x8dVar = this.a;
        vye.h(x8dVar.I);
        jna jnaVar = x8dVar.w;
        vye.h(jnaVar);
        jnaVar.B(new v8d(x8dVar));
    }

    @Override // i15
    public final void onConnectionFailed(ft2 ft2Var) {
        x8d x8dVar = this.a;
        ReentrantLock reentrantLock = x8dVar.b;
        reentrantLock.lock();
        try {
            if (x8dVar.x && !ft2Var.b()) {
                x8dVar.f();
                x8dVar.b();
            } else {
                x8dVar.g(ft2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // h15
    public final void onConnectionSuspended(int i) {
    }
}
