// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xh2 extends qe3 {
    public final qo F = new qo((int[]) null);
    public final /* synthetic */ ji2 G;

    public xh2(ji2 ji2Var) {
        this.G = ji2Var;
    }

    @Override // qe3
    public final void N() {
        this.F.e();
    }

    @Override // qe3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // qe3
    public final void P(cj9 cj9Var) {
        this.G.c.invalidate();
    }

    @Override // qe3, li9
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
