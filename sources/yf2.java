// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yf2 extends ic3 {
    public final on F = new on(null);
    public final /* synthetic */ kg2 G;

    public yf2(kg2 kg2Var) {
        this.G = kg2Var;
    }

    @Override // ic3
    public final void N() {
        this.F.e();
    }

    @Override // ic3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // ic3
    public final void P(na9 na9Var) {
        this.G.c.invalidate();
    }

    @Override // ic3, w99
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
