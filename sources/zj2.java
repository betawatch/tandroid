// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zj2 implements xra {
    public final /* synthetic */ xj2 a;
    public final /* synthetic */ bk2 b;

    public zj2(bk2 bk2Var, xj2 xj2Var) {
        this.b = bk2Var;
        this.a = xj2Var;
    }

    @Override // xra
    public final void j(int i) {
        bk2 bk2Var = this.b;
        bk2Var.p1 = i;
        bk2Var.z0(true);
    }

    @Override // xra
    public final void m() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        xj2 xj2Var = this.a;
        xj2Var.z(0 - xj2Var.getScrollX(), measuredHeight - xj2Var.getScrollY(), false);
    }
}
