// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xy0 implements vy0 {
    public final b08 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public xy0(fj7 fj7Var) {
        b08 b08Var = fj7Var.e;
        this.a = b08Var;
        b08Var.N(12);
        this.c = b08Var.E() & ep7.d4;
        this.b = b08Var.E();
    }

    @Override // vy0
    public final int a() {
        return -1;
    }

    @Override // vy0
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // vy0
    public final int c() {
        b08 b08Var = this.a;
        int i = this.c;
        if (i == 8) {
            return b08Var.A();
        }
        if (i == 16) {
            return b08Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = b08Var.A();
        this.e = A;
        return (A & ep7.O3) >> 4;
    }
}
