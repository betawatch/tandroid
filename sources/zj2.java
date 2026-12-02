// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zj2 implements yra {
    public final /* synthetic */ xj2 a;
    public final /* synthetic */ bk2 b;

    public zj2(bk2 bk2Var, xj2 xj2Var) {
        this.b = bk2Var;
        this.a = xj2Var;
    }

    @Override // yra
    public final void l(int i) {
        bk2 bk2Var = this.b;
        bk2Var.p1 = i;
        bk2Var.z0(true);
    }

    @Override // yra
    public final void n() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        xj2 xj2Var = this.a;
        xj2Var.z(0 - xj2Var.getScrollX(), measuredHeight - xj2Var.getScrollY(), false);
    }
}
