// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z2b implements a31 {
    public final int[] a = new int[2];
    public final /* synthetic */ my0 b;
    public final /* synthetic */ t4b c;

    public z2b(t4b t4bVar, my0 my0Var) {
        this.c = t4bVar;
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
        e3b e3bVar = this.c.P1;
        e3bVar.getLocationInWindow(iArr);
        return bm.M(4.0f) + (height - ((int) (e3bVar.b() + iArr[1])));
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
