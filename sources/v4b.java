// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class v4b implements x21 {
    public final int[] a = new int[2];
    public final /* synthetic */ iy0 b;
    public final /* synthetic */ o6b c;

    public v4b(o6b o6bVar, iy0 iy0Var) {
        this.c = o6bVar;
        this.b = iy0Var;
    }

    @Override // x21
    public final boolean a() {
        return true;
    }

    @Override // x21
    public final boolean d() {
        return true;
    }

    @Override // x21
    public final int e(int i) {
        iy0 iy0Var = this.b;
        int[] iArr = this.a;
        iy0Var.getLocationInWindow(iArr);
        int height = (iy0Var.getHeight() + iArr[1]) - iy0Var.getPaddingBottom();
        a5b a5bVar = this.c.P1;
        a5bVar.getLocationInWindow(iArr);
        return bm.M(4.0f) + (height - ((int) (a5bVar.b() + iArr[1])));
    }

    @Override // x21
    public final boolean f(int i) {
        return false;
    }

    @Override // x21
    public final int h(int i) {
        return 0;
    }

    @Override // x21
    public final void b(float f) {
    }

    @Override // x21
    public final void c(b41 b41Var) {
    }

    @Override // x21
    public final void g(b41 b41Var) {
    }
}
