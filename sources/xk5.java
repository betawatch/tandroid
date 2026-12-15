// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xk5 extends g03 implements rg3 {
    public final Handler c;
    public final boolean d;
    public final xk5 e;

    public xk5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new xk5(handler, true);
    }

    @Override // rg3
    public final es3 a(long j, z2c z2cVar, d03 d03Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(z2cVar, j)) {
            return new wk5(this, z2cVar, (byte) 0);
        }
        f(d03Var, z2cVar);
        return bv7.a;
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        p1e p1eVar = new p1e(jc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(p1eVar, j)) {
            jc1Var.u(new g53(this, p1eVar, (byte) 3));
        } else {
            f(jc1Var.e, p1eVar);
        }
    }

    @Override // g03
    public final void c(d03 d03Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(d03Var, runnable);
    }

    @Override // g03
    public final boolean d(d03 d03Var) {
        return (this.d && gy5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xk5)) {
            return false;
        }
        xk5 xk5Var = (xk5) obj;
        return xk5Var.c == this.c && xk5Var.d == this.d;
    }

    public final void f(d03 d03Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        u16 u16Var = (u16) d03Var.get(cm5.c);
        if (u16Var != null) {
            u16Var.cancel(cancellationException);
        }
        mf3 mf3Var = bs3.a;
        me3.c.c(d03Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // g03
    public final String toString() {
        xk5 xk5Var;
        String str;
        mf3 mf3Var = bs3.a;
        xk5 xk5Var2 = vp6.a;
        if (this == xk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                xk5Var = xk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                xk5Var = null;
            }
            str = this == xk5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? jo4.o(handler, ".immediate") : handler;
    }
}
