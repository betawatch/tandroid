// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vk2 implements dva {
    public final /* synthetic */ tk2 a;
    public final /* synthetic */ xk2 b;

    public vk2(xk2 xk2Var, tk2 tk2Var) {
        this.b = xk2Var;
        this.a = tk2Var;
    }

    @Override // dva
    public final void k(int i) {
        xk2 xk2Var = this.b;
        xk2Var.p1 = i;
        xk2Var.z0(true);
    }

    @Override // dva
    public final void n() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        tk2 tk2Var = this.a;
        tk2Var.z(0 - tk2Var.getScrollX(), measuredHeight - tk2Var.getScrollY(), false);
    }
}
