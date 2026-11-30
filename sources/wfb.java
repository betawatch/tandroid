// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class wfb implements s11 {
    public final float[] a = new float[2];
    public final /* synthetic */ xfb b;

    public wfb(xfb xfbVar) {
        this.b = xfbVar;
    }

    @Override // s11
    public final boolean a() {
        return true;
    }

    @Override // s11
    public final boolean d() {
        return true;
    }

    @Override // s11
    public final int e(int i) {
        jgb jgbVar = this.b.y0;
        t98 w = jgbVar.w();
        if (w == null) {
            return 0;
        }
        z88 z88Var = w.S0;
        xfb xfbVar = jgbVar.s;
        float[] fArr = this.a;
        hl.q1(z88Var, xfbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + z88Var.getMeasuredHeight()));
    }

    @Override // s11
    public final boolean f(int i) {
        return false;
    }

    @Override // s11
    public final int h(int i) {
        return 0;
    }

    @Override // s11
    public final void b(float f) {
    }

    @Override // s11
    public final void c(w21 w21Var) {
    }

    @Override // s11
    public final void g(w21 w21Var) {
    }
}
