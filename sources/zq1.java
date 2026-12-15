// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zq1 implements zr8 {
    public boolean a = true;
    public final /* synthetic */ jd9 b;

    public zq1(jd9 jd9Var) {
        this.b = jd9Var;
    }

    @Override // zr8
    public final void a(float f, float f2) {
        jd9 jd9Var = this.b;
        if (f == 0.0f && !this.a) {
            jd9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            jd9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
