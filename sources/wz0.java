// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wz0 implements uz0 {
    public final n08 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public wz0(ak7 ak7Var) {
        n08 n08Var = ak7Var.e;
        this.a = n08Var;
        n08Var.N(12);
        this.c = n08Var.E() & op7.d4;
        this.b = n08Var.E();
    }

    @Override // uz0
    public final int a() {
        return -1;
    }

    @Override // uz0
    public final int b() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // uz0
    public final int c() {
        n08 n08Var = this.a;
        int i = this.c;
        if (i == 8) {
            return n08Var.A();
        }
        if (i == 16) {
            return n08Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = n08Var.A();
        this.e = A;
        return (A & op7.O3) >> 4;
    }
}
