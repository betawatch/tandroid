// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wr1 implements ty8 {
    public boolean a = true;
    public final /* synthetic */ hk9 b;

    public wr1(hk9 hk9Var) {
        this.b = hk9Var;
    }

    @Override // ty8
    public final void a(float f, float f2) {
        hk9 hk9Var = this.b;
        if (f == 0.0f && !this.a) {
            hk9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            hk9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
