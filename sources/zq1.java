// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zq1 implements cs8 {
    public boolean a = true;
    public final /* synthetic */ md9 b;

    public zq1(md9 md9Var) {
        this.b = md9Var;
    }

    @Override // cs8
    public final void a(float f, float f2) {
        md9 md9Var = this.b;
        if (f == 0.0f && !this.a) {
            md9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            md9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
