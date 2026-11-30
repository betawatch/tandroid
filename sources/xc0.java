// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xc0 implements ta1 {
    public final wc0[] a;

    public xc0(wc0[] wc0VarArr) {
        this.a = wc0VarArr;
    }

    @Override // ta1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (wc0 wc0Var : this.a) {
            rp3 rp3Var = wc0Var.f;
            if (rp3Var == null) {
                xt5.e("handle");
                throw null;
            }
            rp3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
