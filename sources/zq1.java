// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zq1 implements as8 {
    public boolean a = true;
    public final /* synthetic */ kd9 b;

    public zq1(kd9 kd9Var) {
        this.b = kd9Var;
    }

    @Override // as8
    public final void a(float f, float f2) {
        kd9 kd9Var = this.b;
        if (f == 0.0f && !this.a) {
            kd9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            kd9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
