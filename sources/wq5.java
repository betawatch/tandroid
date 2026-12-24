// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wq5 extends n23 implements kk3 {
    public final Handler c;
    public final boolean d;
    public final wq5 e;

    public wq5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new wq5(handler, true);
    }

    @Override // kk3
    public final aw3 a(long j, ndc ndcVar, k23 k23Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(ndcVar, j)) {
            return new vq5(this, ndcVar, (byte) 0);
        }
        i(k23Var, ndcVar);
        return p28.a;
    }

    @Override // kk3
    public final void b(long j, zd1 zd1Var) {
        mee meeVar = new mee((Object) zd1Var, (Object) this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(meeVar, j)) {
            zd1Var.u(new o73(this, meeVar, (byte) 3));
        } else {
            i(zd1Var.e, meeVar);
        }
    }

    @Override // n23
    public final void d(k23 k23Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        i(k23Var, runnable);
    }

    @Override // n23
    public final boolean e(k23 k23Var) {
        return (this.d && q46.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof wq5)) {
            return false;
        }
        wq5 wq5Var = (wq5) obj;
        return wq5Var.c == this.c && wq5Var.d == this.d;
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    public final void i(k23 k23Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        h86 h86Var = (h86) k23Var.get(nu7.b);
        if (h86Var != null) {
            h86Var.cancel(cancellationException);
        }
        mi3 mi3Var = xv3.a;
        kh3.c.d(k23Var, runnable);
    }

    @Override // n23
    public final String toString() {
        wq5 wq5Var;
        String str;
        mi3 mi3Var = xv3.a;
        wq5 wq5Var2 = mw6.a;
        if (this == wq5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                wq5Var = wq5Var2.e;
            } catch (UnsupportedOperationException unused) {
                wq5Var = null;
            }
            str = this == wq5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? rl4.q(handler, ".immediate") : handler;
    }
}
