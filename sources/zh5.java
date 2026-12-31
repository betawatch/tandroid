// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zh5 extends xx2 implements qf3 {
    public final Handler c;
    public final boolean d;
    public final zh5 e;

    public zh5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new zh5(handler, true);
    }

    @Override // qf3
    public final er3 a(long j, rze rzeVar, ux2 ux2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(rzeVar, j)) {
            return new yh5(this, rzeVar, (byte) 0);
        }
        i(ux2Var, rzeVar);
        return ds7.a;
    }

    @Override // qf3
    public final void b(long j, xb1 xb1Var) {
        hzg hzgVar = new hzg((Object) xb1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(hzgVar, j)) {
            xb1Var.u(new u23(this, hzgVar, (byte) 3));
        } else {
            i(xb1Var.e, hzgVar);
        }
    }

    @Override // xx2
    public final void d(ux2 ux2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        i(ux2Var, runnable);
    }

    @Override // xx2
    public final boolean e(ux2 ux2Var) {
        return (this.d && lv5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zh5)) {
            return false;
        }
        zh5 zh5Var = (zh5) obj;
        return zh5Var.c == this.c && zh5Var.d == this.d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    public final void i(ux2 ux2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        xy5 xy5Var = (xy5) ux2Var.get(fk7.c);
        if (xy5Var != null) {
            xy5Var.cancel(cancellationException);
        }
        sd3 sd3Var = br3.a;
        rc3.c.d(ux2Var, runnable);
    }

    @Override // xx2
    public final String toString() {
        zh5 zh5Var;
        String str;
        sd3 sd3Var = br3.a;
        zh5 zh5Var2 = bn6.a;
        if (this == zh5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                zh5Var = zh5Var2.e;
            } catch (UnsupportedOperationException unused) {
                zh5Var = null;
            }
            str = this == zh5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? of4.r(handler, ".immediate") : handler;
    }
}
