// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yj5 extends wz2 implements fg3 {
    public final Handler c;
    public final boolean d;
    public final yj5 e;

    public yj5(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
        this.e = z ? this : new yj5(handler, true);
    }

    @Override // fg3
    public final or3 a(long j, b1c b1cVar, tz2 tz2Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(b1cVar, j)) {
            return new xj5(this, b1cVar, (byte) 0);
        }
        f(tz2Var, b1cVar);
        return lu7.a;
    }

    @Override // fg3
    public final void b(long j, gc1 gc1Var) {
        qzd qzdVar = new qzd(gc1Var, this, (byte) 5);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.c.postDelayed(qzdVar, j)) {
            gc1Var.u(new u43(this, qzdVar, (byte) 3));
        } else {
            f(gc1Var.e, qzdVar);
        }
    }

    @Override // wz2
    public final void c(tz2 tz2Var, Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        f(tz2Var, runnable);
    }

    @Override // wz2
    public final boolean d(tz2 tz2Var) {
        return (this.d && hx5.a(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yj5)) {
            return false;
        }
        yj5 yj5Var = (yj5) obj;
        return yj5Var.c == this.c && yj5Var.d == this.d;
    }

    public final void f(tz2 tz2Var, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        v06 v06Var = (v06) tz2Var.get(dl5.c);
        if (v06Var != null) {
            v06Var.cancel(cancellationException);
        }
        af3 af3Var = lr3.a;
        ae3.c.c(tz2Var, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.c) ^ (this.d ? 1231 : 1237);
    }

    @Override // wz2
    public final String toString() {
        yj5 yj5Var;
        String str;
        af3 af3Var = lr3.a;
        yj5 yj5Var2 = wo6.a;
        if (this == yj5Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                yj5Var = yj5Var2.e;
            } catch (UnsupportedOperationException unused) {
                yj5Var = null;
            }
            str = this == yj5Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String handler = this.c.toString();
        return this.d ? bh4.o(handler, ".immediate") : handler;
    }
}
