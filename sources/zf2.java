// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zf2 extends lc3 {
    public final pn F = new pn((int[]) null);
    public final /* synthetic */ lg2 G;

    public zf2(lg2 lg2Var) {
        this.G = lg2Var;
    }

    @Override // lc3
    public final void N() {
        this.F.e();
    }

    @Override // lc3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // lc3
    public final void P(ub9 ub9Var) {
        this.G.c.invalidate();
    }

    @Override // lc3, cb9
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
