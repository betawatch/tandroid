// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vg2 extends hd3 {
    public final qo F = new qo((int[]) null);
    public final /* synthetic */ hh2 G;

    public vg2(hh2 hh2Var) {
        this.G = hh2Var;
    }

    @Override // hd3
    public final void N() {
        this.F.e();
    }

    @Override // hd3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // hd3
    public final void P(xa9 xa9Var) {
        this.G.c.invalidate();
    }

    @Override // hd3, fa9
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
