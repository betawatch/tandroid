// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xy0 implements vy0 {
    public final i18 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public xy0(hk7 hk7Var) {
        i18 i18Var = hk7Var.e;
        this.a = i18Var;
        i18Var.N(12);
        this.c = i18Var.E() & lq7.d4;
        this.b = i18Var.E();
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
        i18 i18Var = this.a;
        int i = this.c;
        if (i == 8) {
            return i18Var.A();
        }
        if (i == 16) {
            return i18Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = i18Var.A();
        this.e = A;
        return (A & lq7.O3) >> 4;
    }
}
