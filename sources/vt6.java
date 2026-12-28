// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vt6 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ wt6 b;

    public vt6(wt6 wt6Var, et6 et6Var) {
        this.b = wt6Var;
        Handler r = t7f.r(this);
        this.a = r;
        et6Var.p(this, r);
    }

    public final void a(long j) {
        Surface surface;
        wt6 wt6Var = this.b;
        cj9 cj9Var = wt6Var.f1;
        if (this != wt6Var.T1 || wt6Var.f0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            wt6Var.P0 = true;
            return;
        }
        try {
            wt6Var.I0(j);
            edf edfVar = wt6Var.O1;
            if (!edfVar.equals(edf.d) && !edfVar.equals(wt6Var.P1)) {
                wt6Var.P1 = edfVar;
                cj9Var.N0(edfVar);
            }
            wt6Var.R0.e++;
            vaf vafVar = wt6Var.i1;
            boolean z = vafVar.e != 3;
            vafVar.e = 3;
            vafVar.k.getClass();
            vafVar.g = t7f.X(SystemClock.elapsedRealtime());
            if (z && (surface = wt6Var.y1) != null) {
                cj9Var.M0(surface);
                wt6Var.B1 = true;
            }
            wt6Var.n0(j);
        } catch (n94 e) {
            wt6Var.Q0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = t7f.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
