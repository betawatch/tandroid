// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
