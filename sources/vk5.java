// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vk5 extends g03 implements rg3 {
    public final Handler c;
    public final boolean d;
    public final vk5 e;

    public vk5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new vk5(handler, true);
    }

    @Override // rg3
    public final es3 a(long j, x2c x2cVar, d03 d03Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(x2cVar, j)) {
            return new uk5(this, x2cVar, (byte) 0);
        }
        f(d03Var, x2cVar);
        return zu7.a;
    }

    @Override // rg3
    public final void b(long j, jc1 jc1Var) {
        n1e n1eVar = new n1e(jc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(n1eVar, j)) {
            jc1Var.u(new g53(this, n1eVar, (byte) 3));
        } else {
            f(jc1Var.e, n1eVar);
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
        return (this.d && ey5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vk5)) {
            return false;
        }
        vk5 vk5Var = (vk5) obj;
        return vk5Var.c == this.c && vk5Var.d == this.d;
    }

    public final void f(d03 d03Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        s16 s16Var = (s16) d03Var.get(am5.c);
        if (s16Var != null) {
            s16Var.cancel(cancellationException);
        }
        mf3 mf3Var = bs3.a;
        me3.c.c(d03Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // g03
    public final String toString() {
        vk5 vk5Var;
        String str;
        mf3 mf3Var = bs3.a;
        vk5 vk5Var2 = tp6.a;
        if (this == vk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                vk5Var = vk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                vk5Var = null;
            }
            str = this == vk5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? jo4.o(handler, ".immediate") : handler;
    }
}
