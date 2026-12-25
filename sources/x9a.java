// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class x9a {
    public final nx7 a;
    public final int b;
    public final ct7 c;
    public boolean d;

    public x9a(gx4 gx4Var, nx7 nx7Var) {
        this.a = nx7Var;
        this.c = gx4Var.m;
        this.b = cpf.b(gx4Var.t);
    }

    public static String i(gx4 gx4Var, x06 x06Var) {
        String str = gx4Var.t;
        rq2 rq2Var = gx4Var.L;
        str.getClass();
        boolean m = lt7.m(str);
        i16 i16Var = new i16(4);
        i16Var.f(str);
        if (m) {
            i16Var.c("video/hevc");
            i16Var.c("video/avc");
        }
        i16Var.g(x06Var);
        x06 c = i16Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (x06Var.contains(str2)) {
                if (m && rq2.h(rq2Var)) {
                    if (!oa4.f(str2, rq2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!oa4.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract qh5 j(o14 o14Var, gx4 gx4Var, int i);

    public abstract ze3 k();

    public abstract gx4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
