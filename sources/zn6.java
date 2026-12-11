// default package

import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zn6 extends gcd {
    public final HashMap l;
    public final HashMap m;

    public zn6(bi0 bi0Var) {
        super(new ir6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override // bi0
    public final ez6 c(b57 b57Var, x27 x27Var, long j) {
        return this.k.c(b57Var, x27Var, j);
    }

    @Override // gcd, bi0
    public final j0c h() {
        return new yn6(((ir6) this.k).o, (byte) 0);
    }

    @Override // gcd, bi0
    public final boolean j() {
        return false;
    }

    @Override // bi0
    public final void o(ez6 ez6Var) {
        this.k.o(ez6Var);
        b57 b57Var = (b57) this.m.remove(ez6Var);
        if (b57Var != null) {
            this.l.remove(b57Var);
        }
    }

    @Override // gcd
    public final b57 z(b57 b57Var) {
        return b57Var;
    }
}
