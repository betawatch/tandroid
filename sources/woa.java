// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class woa extends fa9 {
    public boolean m;
    public boolean n;

    public woa() {
        this.a = null;
        this.b = new ArrayList();
        this.c = (short) 120;
        this.d = (short) 120;
        this.e = (short) 250;
        this.f = (short) 250;
        this.g = (short) 250;
        this.l = (short) 0;
        this.m = true;
    }

    @Override // fa9
    public boolean a(xa9 xa9Var, b39 b39Var, b39 b39Var2) {
        int i;
        int i2;
        if (b39Var != null && ((i = b39Var.b) != (i2 = b39Var2.b) || b39Var.c != b39Var2.c || this.n)) {
            return r(xa9Var, b39Var, i, b39Var.c, i2, b39Var2.c);
        }
        p(xa9Var);
        return true;
    }

    public abstract void p(xa9 xa9Var);

    public abstract boolean q(xa9 xa9Var, xa9 xa9Var2, b39 b39Var, int i, int i2, int i3, int i4);

    public abstract boolean r(xa9 xa9Var, b39 b39Var, int i, int i2, int i3, int i4);

    public abstract void s(xa9 xa9Var, b39 b39Var);

    public boolean t(xa9 xa9Var) {
        return !this.m || xa9Var.h();
    }

    public final void u(xa9 xa9Var) {
        w(xa9Var);
        d(xa9Var);
    }

    public final void v(xa9 xa9Var) {
        x(xa9Var);
        d(xa9Var);
    }

    public abstract void y();

    public void w(xa9 xa9Var) {
    }

    public void x(xa9 xa9Var) {
    }
}
