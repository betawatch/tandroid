// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zo6 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ ap6 b;

    public zo6(ap6 ap6Var, ho6 ho6Var) {
        this.b = ap6Var;
        Handler q = ifc.q(this);
        this.a = q;
        ho6Var.m(this, q);
    }

    public final void a(long j) {
        Surface surface;
        ap6 ap6Var = this.b;
        ufb ufbVar = ap6Var.c1;
        if (this != ap6Var.Q1 || ap6Var.c0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            ap6Var.M0 = true;
            return;
        }
        try {
            ap6Var.I0(j);
            ijc ijcVar = ap6Var.L1;
            if (!ijcVar.equals(ijc.d) && !ijcVar.equals(ap6Var.M1)) {
                ap6Var.M1 = ijcVar;
                ufbVar.r(ijcVar);
            }
            ap6Var.O0.e++;
            whc whcVar = ap6Var.f1;
            boolean z = whcVar.e != 3;
            whcVar.e = 3;
            whcVar.k.getClass();
            whcVar.g = ifc.T(SystemClock.elapsedRealtime());
            if (z && (surface = ap6Var.v1) != null) {
                ufbVar.q(surface);
                ap6Var.y1 = true;
            }
            ap6Var.n0(j);
        } catch (i74 e) {
            ap6Var.N0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = ifc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
