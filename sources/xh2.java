// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xh2 extends ve3 {
    public final qo F = new qo((int[]) null);
    public final /* synthetic */ ji2 G;

    public xh2(ji2 ji2Var) {
        this.G = ji2Var;
    }

    @Override // ve3
    public final void N() {
        this.F.e();
    }

    @Override // ve3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // ve3
    public final void P(bh9 bh9Var) {
        this.G.c.invalidate();
    }

    @Override // ve3, kg9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            this.F.d();
        }
        super.m();
    }
}
