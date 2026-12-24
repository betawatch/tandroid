// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class xaa {
    public final by7 a;
    public final int b;
    public final qt7 c;
    public boolean d;

    public xaa(ix4 ix4Var, by7 by7Var) {
        this.a = by7Var;
        this.c = ix4Var.m;
        this.b = kqf.b(ix4Var.t);
    }

    public static String i(ix4 ix4Var, b16 b16Var) {
        String str = ix4Var.t;
        tq2 tq2Var = ix4Var.L;
        str.getClass();
        boolean m = zt7.m(str);
        m16 m16Var = new m16(4);
        m16Var.f(str);
        if (m) {
            m16Var.c("video/hevc");
            m16Var.c("video/avc");
        }
        m16Var.g(b16Var);
        b16 c = m16Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (b16Var.contains(str2)) {
                if (m && tq2.h(tq2Var)) {
                    if (!qa4.f(str2, tq2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!qa4.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract uh5 j(q14 q14Var, ix4 ix4Var, int i);

    public abstract bf3 k();

    public abstract ix4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
