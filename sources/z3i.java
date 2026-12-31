// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class z3i {
    public static jl8 a(jl8 jl8Var, jl8 jl8Var2) {
        if (jl8Var != null) {
            rm4 rm4Var = jl8Var.a;
            if (jl8Var2 != null) {
                il8 il8Var = new il8();
                for (int i = 0; i < rm4Var.a.size(); i++) {
                    if (jl8Var2.a(rm4Var.a(i))) {
                        il8Var.a.c(rm4Var.a(i));
                    }
                }
                return il8Var.b();
            }
        }
        return jl8.b;
    }

    public static void b(nl8 nl8Var, m07 m07Var) {
        int i = m07Var.b;
        long j = m07Var.c;
        vr5 vr5Var = m07Var.a;
        if (i == -1) {
            if (nl8Var.m0(20)) {
                nl8Var.N0(vr5Var);
                return;
            } else {
                if (vr5Var.isEmpty()) {
                    return;
                }
                nl8Var.D0((ww6) vr5Var.get(0));
                return;
            }
        }
        if (nl8Var.m0(20)) {
            nl8Var.T(vr5Var, m07Var.b, j);
        } else {
            if (vr5Var.isEmpty()) {
                return;
            }
            nl8Var.r((ww6) vr5Var.get(0), j);
        }
    }
}
