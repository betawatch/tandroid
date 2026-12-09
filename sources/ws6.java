// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ws6 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ xs6 b;

    public ws6(xs6 xs6Var, fs6 fs6Var) {
        this.b = xs6Var;
        Handler q = wkc.q(this);
        this.a = q;
        fs6Var.m(this, q);
    }

    public final void a(long j) {
        Surface surface;
        xs6 xs6Var = this.b;
        vec vecVar = xs6Var.c1;
        if (this != xs6Var.Q1 || xs6Var.c0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            xs6Var.M0 = true;
            return;
        }
        try {
            xs6Var.I0(j);
            zoc zocVar = xs6Var.L1;
            if (!zocVar.equals(zoc.d) && !zocVar.equals(xs6Var.M1)) {
                xs6Var.M1 = zocVar;
                vecVar.v(zocVar);
            }
            xs6Var.O0.e++;
            nnc nncVar = xs6Var.f1;
            boolean z = nncVar.e != 3;
            nncVar.e = 3;
            nncVar.k.getClass();
            nncVar.g = wkc.T(SystemClock.elapsedRealtime());
            if (z && (surface = xs6Var.v1) != null) {
                vecVar.u(surface);
                xs6Var.y1 = true;
            }
            xs6Var.n0(j);
        } catch (n84 e) {
            xs6Var.N0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = wkc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
