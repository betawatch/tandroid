// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zk5 extends kz2 implements gh3 {
    public final Handler c;
    public final boolean d;
    public final zk5 e;

    public zk5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new zk5(handler, true);
    }

    @Override // gh3
    public final ts3 a(long j, tne tneVar, hz2 hz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(tneVar, j)) {
            return new yk5(this, tneVar, (byte) 0);
        }
        i(hz2Var, tneVar);
        return fv7.a;
    }

    @Override // gh3
    public final void b(long j, lc1 lc1Var) {
        zng zngVar = new zng((Object) lc1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(zngVar, j)) {
            lc1Var.u(new i43(this, zngVar, (byte) 3));
        } else {
            i(lc1Var.e, zngVar);
        }
    }

    @Override // kz2
    public final void d(hz2 hz2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        i(hz2Var, runnable);
    }

    @Override // kz2
    public final boolean e(hz2 hz2Var) {
        return (this.d && uy5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zk5)) {
            return false;
        }
        zk5 zk5Var = (zk5) obj;
        return zk5Var.c == this.c && zk5Var.d == this.d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    public final void i(hz2 hz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        h26 h26Var = (h26) hz2Var.get(gn7.b);
        if (h26Var != null) {
            h26Var.cancel(cancellationException);
        }
        jf3 jf3Var = qs3.a;
        he3.c.d(hz2Var, runnable);
    }

    @Override // kz2
    public final String toString() {
        zk5 zk5Var;
        String str;
        jf3 jf3Var = qs3.a;
        zk5 zk5Var2 = xp6.a;
        if (this == zk5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                zk5Var = zk5Var2.e;
            } catch (UnsupportedOperationException unused) {
                zk5Var = null;
            }
            str = this == zk5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? rh4.q(handler, ".immediate") : handler;
    }
}
