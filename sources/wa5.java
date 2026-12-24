// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wa5 implements cqc {
    public final /* synthetic */ lb5 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ l61 d;
    public final /* synthetic */ pb5 e;
    public final /* synthetic */ ls7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ k0c h;

    public /* synthetic */ wa5(lb5 lb5Var, boolean[] zArr, l61 l61Var, l61 l61Var2, pb5 pb5Var, ls7 ls7Var, boolean[] zArr2, k0c k0cVar) {
        this.a = lb5Var;
        this.b = zArr;
        this.c = l61Var;
        this.d = l61Var2;
        this.e = pb5Var;
        this.f = ls7Var;
        this.g = zArr2;
        this.h = k0cVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        lb5 lb5Var = this.a;
        if (lb5Var.m || lb5Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            l61 l61Var = this.c;
            l61Var.setEnabled(false);
            l61 l61Var2 = this.d;
            l61Var2.setEnabled(false);
            (bool.booleanValue() ? l61Var2 : l61Var).setLoading(true);
            this.e.e(lb5Var, bool.booleanValue(), new bb5(l61Var, l61Var2, this.f, this.g, this.h, lb5Var, zArr));
        }
    }
}
