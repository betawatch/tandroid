// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vw8 implements psc {
    public int a = 0;
    public byte b;
    public final /* synthetic */ xw8 c;

    public vw8(xw8 xw8Var) {
        this.c = xw8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // psc
    public final void a(int i) {
        int i2 = this.a;
        xw8 xw8Var = this.c;
        ?? r2 = xw8Var.E;
        if (i2 == 0) {
            if (i <= r2) {
                xw8Var.n = (byte) 1;
            } else {
                xw8Var.n = (byte) 2;
            }
            xw8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // psc
    public final void b(float f, int i, int i2) {
        xw8 xw8Var = this.c;
        xw8Var.y = i;
        xw8Var.x = f;
        xw8Var.d();
    }

    @Override // psc
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            xw8 xw8Var = this.c;
            xw8Var.n = b;
            xw8Var.b();
        }
    }
}
