// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wp8 implements brf {
    public int a = 0;
    public byte b;
    public final /* synthetic */ zp8 c;

    public wp8(zp8 zp8Var) {
        this.c = zp8Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // brf
    public final void a(int i) {
        int i2 = this.a;
        zp8 zp8Var = this.c;
        ?? r2 = zp8Var.H;
        if (i2 == 0) {
            if (i <= r2) {
                zp8Var.n = (byte) 1;
            } else {
                zp8Var.n = (byte) 2;
            }
            zp8Var.b();
            return;
        }
        if (i <= r2) {
            this.b = (byte) 1;
        } else {
            this.b = (byte) 2;
        }
    }

    @Override // brf
    public final void b(float f, int i, int i2) {
        zp8 zp8Var = this.c;
        zp8Var.y = i;
        zp8Var.x = f;
        zp8Var.d();
    }

    @Override // brf
    public final void c(int i) {
        this.a = i;
        if (i == 0) {
            byte b = this.b;
            zp8 zp8Var = this.c;
            zp8Var.n = b;
            zp8Var.b();
        }
    }
}
