// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xf2 extends ad3 {
    public final ep F = new ep((int[]) null);
    public final /* synthetic */ ig2 G;

    public xf2(ig2 ig2Var) {
        this.G = ig2Var;
    }

    @Override // ad3
    public final void N() {
        this.F.e();
    }

    @Override // ad3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // ad3
    public final void P(rc9 rc9Var) {
        this.G.c.invalidate();
    }

    @Override // ad3, ac9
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
