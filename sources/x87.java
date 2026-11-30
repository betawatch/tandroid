// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class x87 extends jb2 {
    public Runnable W;

    @Override // jb2, lc3
    public final void N() {
        super.N();
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
            this.W = null;
        }
        w87 w87Var = new w87(this, (byte) 0);
        this.W = w87Var;
        hl.d3(w87Var);
    }

    @Override // jb2
    public final void V() {
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
            this.W = null;
        }
        if (g11.a) {
            ed4.b("chatItemAnimator disable notifications");
        }
    }

    @Override // jb2, lc3, cb9
    public final void g() {
        super.g();
        Runnable runnable = this.W;
        if (runnable != null) {
            hl.r(runnable);
        }
        w87 w87Var = new w87(this, (byte) 1);
        this.W = w87Var;
        hl.d3(w87Var);
    }

    @Override // lc3
    public final void F() {
    }
}
