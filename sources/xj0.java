// default package

import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class xj0 extends umc {
    public Executor b;
    public wyd c;
    public tj0 d;
    public sj0 e;
    public f50 f;
    public ni2 g;
    public wj0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public cn7 p;
    public cn7 q;
    public cn7 r;
    public cn7 s;
    public cn7 t;
    public cn7 v;
    public cn7 x;
    public cn7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(cn7 cn7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            cn7Var.i(obj);
        } else {
            cn7Var.g(obj);
        }
    }

    public final int c() {
        tj0 tj0Var = this.d;
        if (tj0Var != null) {
            return eyd.a(tj0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        cn7 cn7Var = this.x;
        if (cn7Var == null) {
            cn7Var = new cn7();
            this.x = cn7Var;
        }
        f(cn7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        cn7 cn7Var = this.t;
        if (cn7Var == null) {
            cn7Var = new cn7();
            this.t = cn7Var;
        }
        f(cn7Var, Boolean.valueOf(z));
    }
}
