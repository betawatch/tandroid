// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xq1 implements st8 {
    public boolean a = true;
    public final /* synthetic */ hf9 b;

    public xq1(hf9 hf9Var) {
        this.b = hf9Var;
    }

    @Override // st8
    public final void a(float f, float f2) {
        hf9 hf9Var = this.b;
        if (f == 0.0f && !this.a) {
            hf9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            hf9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
