// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class vw9 {
    public final tn7 a;
    public final int b;
    public final ij7 c;
    public boolean d;

    public vw9(qq4 qq4Var, tn7 tn7Var) {
        this.a = tn7Var;
        this.c = qq4Var.m;
        this.b = qdi.b(qq4Var.t);
    }

    public static String i(qq4 qq4Var, vr5 vr5Var) {
        String str = qq4Var.t;
        jm2 jm2Var = qq4Var.L;
        str.getClass();
        boolean m = rj7.m(str);
        gs5 gs5Var = new gs5(4);
        gs5Var.f(str);
        if (m) {
            gs5Var.f("video/hevc");
            gs5Var.f("video/avc");
        }
        gs5Var.g(vr5Var);
        vr5 c = gs5Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (vr5Var.contains(str2)) {
                if (m && jm2.h(jm2Var)) {
                    if (!x44.f(str2, jm2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!x44.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract pa5 j(tw3 tw3Var, qq4 qq4Var, int i);

    public abstract ia3 k();

    public abstract qq4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
