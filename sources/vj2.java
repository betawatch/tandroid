// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vj2 extends lh3 {
    public final pp F = new pp((int[]) null);
    public final /* synthetic */ hk2 G;

    public vj2(hk2 hk2Var) {
        this.G = hk2Var;
    }

    @Override // lh3
    public final void N() {
        this.F.e();
    }

    @Override // lh3
    public final void O() {
        this.G.c.invalidate();
    }

    @Override // lh3
    public final void P(pp9 pp9Var) {
        this.G.c.invalidate();
    }

    @Override // lh3, yo9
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
