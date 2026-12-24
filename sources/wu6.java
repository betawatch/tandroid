// default package

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class wu6 implements Handler.Callback {
    public final Handler a;
    public final /* synthetic */ xu6 b;

    public wu6(xu6 xu6Var, gu6 gu6Var) {
        this.b = xu6Var;
        Handler q = spc.q(this);
        this.a = q;
        gu6Var.q(this, q);
    }

    public final void a(long j) {
        Surface surface;
        xu6 xu6Var = this.b;
        zob zobVar = xu6Var.c1;
        if (this != xu6Var.Q1 || xu6Var.c0 == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            xu6Var.M0 = true;
            return;
        }
        try {
            xu6Var.I0(j);
            buc bucVar = xu6Var.L1;
            if (!bucVar.equals(buc.d) && !bucVar.equals(xu6Var.M1)) {
                xu6Var.M1 = bucVar;
                zobVar.z(bucVar);
            }
            xu6Var.O0.e++;
            msc mscVar = xu6Var.f1;
            boolean z = mscVar.e != 3;
            mscVar.e = 3;
            mscVar.k.getClass();
            mscVar.g = spc.T(SystemClock.elapsedRealtime());
            if (z && (surface = xu6Var.v1) != null) {
                zobVar.x(surface);
                xu6Var.y1 = true;
            }
            xu6Var.n0(j);
        } catch (a94 e) {
            xu6Var.N0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        String str = spc.a;
        a(((i & 4294967295L) << 32) | (i2 & 4294967295L));
        return true;
    }
}
