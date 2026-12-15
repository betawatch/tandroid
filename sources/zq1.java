// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zq1 implements wr8 {
    public boolean a = true;
    public final /* synthetic */ gd9 b;

    public zq1(gd9 gd9Var) {
        this.b = gd9Var;
    }

    @Override // wr8
    public final void a(float f, float f2) {
        gd9 gd9Var = this.b;
        if (f == 0.0f && !this.a) {
            gd9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            gd9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
