// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class xtb implements s31 {
    public final float[] a = new float[2];
    public final /* synthetic */ ytb b;

    public xtb(ytb ytbVar) {
        this.b = ytbVar;
    }

    @Override // s31
    public final boolean a() {
        return true;
    }

    @Override // s31
    public final boolean d() {
        return true;
    }

    @Override // s31
    public final int e(int i) {
        kub kubVar = this.b.m0;
        xl8 x = kubVar.x();
        if (x == null) {
            return 0;
        }
        el8 el8Var = x.G0;
        ytb ytbVar = kubVar.s;
        float[] fArr = this.a;
        cm.s1(el8Var, ytbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + el8Var.getMeasuredHeight()));
    }

    @Override // s31
    public final boolean f(int i) {
        return false;
    }

    @Override // s31
    public final int h(int i) {
        return 0;
    }

    @Override // s31
    public final void b(float f) {
    }

    @Override // s31
    public final void c(w41 w41Var) {
    }

    @Override // s31
    public final void g(w41 w41Var) {
    }
}
