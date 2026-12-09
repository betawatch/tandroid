// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vk2 implements jva {
    public final /* synthetic */ tk2 a;
    public final /* synthetic */ xk2 b;

    public vk2(xk2 xk2Var, tk2 tk2Var) {
        this.b = xk2Var;
        this.a = tk2Var;
    }

    @Override // jva
    public final void k(int i) {
        xk2 xk2Var = this.b;
        xk2Var.p1 = i;
        xk2Var.z0(true);
    }

    @Override // jva
    public final void n() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        tk2 tk2Var = this.a;
        tk2Var.z(0 - tk2Var.getScrollX(), measuredHeight - tk2Var.getScrollY(), false);
    }
}
