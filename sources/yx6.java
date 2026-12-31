// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yx6 extends pz6 {
    public final String a;
    public final xx6 b;

    public yx6(String str, xx6 xx6Var) {
        this.a = str;
        this.b = xx6Var;
    }

    @Override // pz6
    public final void f(int i) {
        xx6 xx6Var;
        String str = this.a;
        if (str == null || (xx6Var = this.b) == null) {
            return;
        }
        xx6Var.q(i, str);
    }

    @Override // pz6
    public final void i(int i) {
        xx6 xx6Var;
        String str = this.a;
        if (str == null || (xx6Var = this.b) == null) {
            return;
        }
        xx6Var.r(i, str);
    }
}
