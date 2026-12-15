// default package

import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xo6 extends ied {
    public final HashMap l;
    public final HashMap m;

    public xo6(bi0 bi0Var) {
        super(new es6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // bi0
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        return this.k.c(z57Var, v37Var, j);
    }

    @Override // ied, bi0
    public final h2c h() {
        return new wo6(((es6) this.k).o, (byte) 0);
    }

    @Override // ied, bi0
    public final boolean j() {
        return false;
    }

    @Override // bi0
    public final void o(c07 c07Var) {
        this.k.o(c07Var);
        z57 z57Var = (z57) this.m.remove(c07Var);
        if (z57Var != null) {
            this.l.remove(z57Var);
        }
    }

    @Override // ied
    public final z57 z(z57 z57Var) {
        return z57Var;
    }
}
