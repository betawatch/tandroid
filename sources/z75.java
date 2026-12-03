// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z75 implements pic {
    public final /* synthetic */ n85 a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ a61 c;
    public final /* synthetic */ a61 d;
    public final /* synthetic */ r85 e;
    public final /* synthetic */ uo7 f;
    public final /* synthetic */ boolean[] g;
    public final /* synthetic */ rtb h;

    public /* synthetic */ z75(n85 n85Var, boolean[] zArr, a61 a61Var, a61 a61Var2, r85 r85Var, uo7 uo7Var, boolean[] zArr2, rtb rtbVar) {
        this.a = n85Var;
        this.b = zArr;
        this.c = a61Var;
        this.d = a61Var2;
        this.e = r85Var;
        this.f = uo7Var;
        this.g = zArr2;
        this.h = rtbVar;
    }

    @Override // pic
    public final void a(Object obj) {
        Boolean bool = (Boolean) obj;
        n85 n85Var = this.a;
        if (n85Var.m || n85Var.n) {
            return;
        }
        boolean booleanValue = bool.booleanValue();
        boolean[] zArr = this.b;
        if (booleanValue || zArr[0]) {
            a61 a61Var = this.c;
            a61Var.setEnabled(false);
            a61 a61Var2 = this.d;
            a61Var2.setEnabled(false);
            (bool.booleanValue() ? a61Var2 : a61Var).setLoading(true);
            this.e.e(n85Var, bool.booleanValue(), new d85(a61Var, a61Var2, this.f, this.g, this.h, n85Var, zArr));
        }
    }
}
