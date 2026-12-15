// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y2b implements a31 {
    public final int[] a = new int[2];
    public final /* synthetic */ my0 b;
    public final /* synthetic */ s4b c;

    public y2b(s4b s4bVar, my0 my0Var) {
        this.c = s4bVar;
        this.b = my0Var;
    }

    @Override // a31
    public final boolean a() {
        return true;
    }

    @Override // a31
    public final boolean d() {
        return true;
    }

    @Override // a31
    public final int e(int i) {
        my0 my0Var = this.b;
        int[] iArr = this.a;
        my0Var.getLocationInWindow(iArr);
        int height = (my0Var.getHeight() + iArr[1]) - my0Var.getPaddingBottom();
        d3b d3bVar = this.c.P1;
        d3bVar.getLocationInWindow(iArr);
        return bm.M(4.0f) + (height - ((int) (d3bVar.b() + iArr[1])));
    }

    @Override // a31
    public final boolean f(int i) {
        return false;
    }

    @Override // a31
    public final int h(int i) {
        return 0;
    }

    @Override // a31
    public final void b(float f) {
    }

    @Override // a31
    public final void c(e41 e41Var) {
    }

    @Override // a31
    public final void g(e41 e41Var) {
    }
}
