// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ylb implements l31 {
    public final float[] a = new float[2];
    public final /* synthetic */ zlb b;

    public ylb(zlb zlbVar) {
        this.b = zlbVar;
    }

    @Override // l31
    public final boolean a() {
        return true;
    }

    @Override // l31
    public final boolean d() {
        return true;
    }

    @Override // l31
    public final int e(int i) {
        lmb lmbVar = this.b.m0;
        tg8 x = lmbVar.x();
        if (x == null) {
            return 0;
        }
        ag8 ag8Var = x.G0;
        zlb zlbVar = lmbVar.s;
        float[] fArr = this.a;
        nm.t1(ag8Var, zlbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + ag8Var.getMeasuredHeight()));
    }

    @Override // l31
    public final boolean f(int i) {
        return false;
    }

    @Override // l31
    public final int h(int i) {
        return 0;
    }

    @Override // l31
    public final void b(float f) {
    }

    @Override // l31
    public final void c(o41 o41Var) {
    }

    @Override // l31
    public final void g(o41 o41Var) {
    }
}
