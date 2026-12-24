// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class yvb implements s41 {
    public final float[] a = new float[2];
    public final /* synthetic */ zvb b;

    public yvb(zvb zvbVar) {
        this.b = zvbVar;
    }

    @Override // s41
    public final boolean a() {
        return true;
    }

    @Override // s41
    public final boolean d() {
        return true;
    }

    @Override // s41
    public final int e(int i) {
        lwb lwbVar = this.b.m0;
        jn8 w = lwbVar.w();
        if (w == null) {
            return 0;
        }
        qm8 qm8Var = w.G0;
        zvb zvbVar = lwbVar.s;
        float[] fArr = this.a;
        cn.t1(qm8Var, zvbVar, fArr);
        return (int) (r3.getMeasuredHeight() - (fArr[1] + qm8Var.getMeasuredHeight()));
    }

    @Override // s41
    public final boolean f(int i) {
        return false;
    }

    @Override // s41
    public final int h(int i) {
        return 0;
    }

    @Override // s41
    public final void b(float f) {
    }

    @Override // s41
    public final void c(w51 w51Var) {
    }

    @Override // s41
    public final void g(w51 w51Var) {
    }
}
