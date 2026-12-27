// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x39 implements yme {
    public int a = 0;
    public byte b;
    public final /* synthetic */ z39 c;

    public x39(z39 z39Var) {
        this.c = z39Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // yme
    public final void a(int i) {
        int i2 = this.a;
        z39 z39Var = this.c;
        ?? r2 = z39Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                z39Var.n = (byte) 1;
            } else {
                z39Var.n = (byte) 2;
            }
            z39Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // yme
    public final void b(float f, int i, int i2) {
        z39 z39Var = this.c;
        z39Var.y = i;
        z39Var.x = f;
        z39Var.d();
    }

    @Override // yme
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            z39 z39Var = this.c;
            z39Var.n = b;
            z39Var.b();
        }
    }
}
