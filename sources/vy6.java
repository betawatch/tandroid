// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vy6 extends o07 {
    public final String a;
    public final uy6 b;

    public vy6(String str, uy6 uy6Var) {
        this.a = str;
        this.b = uy6Var;
    }

    @Override // o07
    public final void f(int i) {
        uy6 uy6Var;
        String str = this.a;
        if (str == null || (uy6Var = this.b) == null) {
            return;
        }
        uy6Var.q(i, str);
    }

    @Override // o07
    public final void i(int i) {
        uy6 uy6Var;
        String str = this.a;
        if (str == null || (uy6Var = this.b) == null) {
            return;
        }
        uy6Var.r(i, str);
    }
}
