// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zo6 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ ap6 b;

    public zo6(ap6 ap6Var, io6 io6Var) {
        this.b = ap6Var;
        Handler r = ojf.r(this);
        this.a = r;
        io6Var.o(this, r);
    }

    public final void a(long j) {
        Surface surface;
        ap6 ap6Var = this.b;
        lq8 lq8Var = ap6Var.f1;
        if (this != ap6Var.T1 || ap6Var.f0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            ap6Var.P0 = true;
            return;
        }
        try {
            ap6Var.I0(j);
            bpf bpfVar = ap6Var.O1;
            if (!bpfVar.equals(bpf.d) && !bpfVar.equals(ap6Var.P1)) {
                ap6Var.P1 = bpfVar;
                lq8Var.T(bpfVar);
            }
            ap6Var.R0.e++;
            umf umfVar = ap6Var.i1;
            boolean z = umfVar.e != 3;
            umfVar.e = 3;
            umfVar.k.getClass();
            umfVar.g = ojf.X(SystemClock.elapsedRealtime());
            if (z && (surface = ap6Var.y1) != null) {
                lq8Var.R(surface);
                ap6Var.B1 = true;
            }
            ap6Var.n0(j);
        } catch (v54 e) {
            ap6Var.Q0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = ojf.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
