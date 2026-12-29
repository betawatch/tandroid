// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zx8 implements yif {
    public int a = 0;
    public byte b;
    public final /* synthetic */ cy8 c;

    public zx8(cy8 cy8Var) {
        this.c = cy8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // yif
    public final void a(int i) {
        int i2 = this.a;
        cy8 cy8Var = this.c;
        ?? r2 = cy8Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                cy8Var.n = (byte) 1;
            } else {
                cy8Var.n = (byte) 2;
            }
            cy8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // yif
    public final void b(float f, int i, int i2) {
        cy8 cy8Var = this.c;
        cy8Var.y = i;
        cy8Var.x = f;
        cy8Var.d();
    }

    @Override // yif
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            cy8 cy8Var = this.c;
            cy8Var.n = b;
            cy8Var.b();
        }
    }
}
