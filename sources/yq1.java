// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yq1 implements bq8 {
    public boolean a = true;
    public final /* synthetic */ ib9 b;

    public yq1(ib9 ib9Var) {
        this.b = ib9Var;
    }

    @Override // bq8
    public final void a(float f, float f2) {
        ib9 ib9Var = this.b;
        if (f == 0.0f && !this.a) {
            ib9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            ib9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
