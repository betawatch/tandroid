// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class yeb implements r21 {
    public final float[] a = new float[2];
    public final /* synthetic */ zeb b;

    public yeb(zeb zebVar) {
        this.b = zebVar;
    }

    @Override // r21
    public final boolean a() {
        return true;
    }

    @Override // r21
    public final boolean d() {
        return true;
    }

    @Override // r21
    public final int e(int i) {
        lfb lfbVar = this.b.y0;
        x88 w = lfbVar.w();
        if (w == null) {
            return 0;
        }
        c88 c88Var = w.S0;
        zeb zebVar = lfbVar.s;
        float[] fArr = this.a;
        hm.p1(c88Var, zebVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + c88Var.getMeasuredHeight()));
    }

    @Override // r21
    public final boolean f(int i) {
        return false;
    }

    @Override // r21
    public final int h(int i) {
        return 0;
    }

    @Override // r21
    public final void b(float f) {
    }

    @Override // r21
    public final void c(v31 v31Var) {
    }

    @Override // r21
    public final void g(v31 v31Var) {
    }
}
