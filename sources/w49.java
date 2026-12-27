// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w49 implements noe {
    public int a = 0;
    public byte b;
    public final /* synthetic */ y49 c;

    public w49(y49 y49Var) {
        this.c = y49Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // noe
    public final void a(int i) {
        int i2 = this.a;
        y49 y49Var = this.c;
        ?? r2 = y49Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                y49Var.n = (byte) 1;
            } else {
                y49Var.n = (byte) 2;
            }
            y49Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // noe
    public final void b(float f, int i, int i2) {
        y49 y49Var = this.c;
        y49Var.y = i;
        y49Var.x = f;
        y49Var.d();
    }

    @Override // noe
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            y49 y49Var = this.c;
            y49Var.n = b;
            y49Var.b();
        }
    }
}
