// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vs1 implements g09 {
    public boolean a = true;
    public final /* synthetic */ bm9 b;

    public vs1(bm9 bm9Var) {
        this.b = bm9Var;
    }

    @Override // g09
    public final void a(float f, float f2) {
        bm9 bm9Var = this.b;
        if (f == 0.0f && !this.a) {
            bm9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            bm9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
