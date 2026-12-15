// default package

import android.os.Bundle;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ygd implements f65, g65 {
    public final /* synthetic */ zgd a;

    public /* synthetic */ ygd(zgd zgdVar) {
        this.a = zgdVar;
    }

    @Override // f65
    public final void onConnected(Bundle bundle) {
        zgd zgdVar = this.a;
        j7f.h(zgdVar.I);
        iua iuaVar = zgdVar.w;
        j7f.h(iuaVar);
        iuaVar.B(new xgd(zgdVar));
    }

    @Override // g65
    public final void onConnectionFailed(mv2 mv2Var) {
        zgd zgdVar = this.a;
        ReentrantLock reentrantLock = zgdVar.b;
        reentrantLock.lock();
        try {
            if (zgdVar.x && !mv2Var.b()) {
                zgdVar.e();
                zgdVar.b();
            } else {
                zgdVar.f(mv2Var);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // f65
    public final void onConnectionSuspended(int i) {
    }
}
