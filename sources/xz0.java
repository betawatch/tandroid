// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xz0 implements uz0 {
    public final r18 a;
    public final int b;
    public final int c;
    public int d;
    public short e;

    public xz0(ri7 ri7Var) {
        r18 r18Var = ri7Var.e;
        this.a = r18Var;
        r18Var.N(12);
        this.c = r18Var.E() & jq7.d4;
        this.b = r18Var.E();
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
        r18 r18Var = this.a;
        int i = this.c;
        if (i == 8) {
            return r18Var.A();
        }
        if (i == 16) {
            return r18Var.H();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? A = r18Var.A();
        this.e = A;
        return (A & 240) >> 4;
    }
}
