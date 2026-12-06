// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final r48 f;
    public final r48 g;
    public int h;
    public int i;

    public wz0(r48 r48Var, r48 r48Var2, boolean z) {
        this.g = r48Var;
        this.f = r48Var2;
        this.e = z;
        r48Var2.N(12);
        this.a = r48Var2.E();
        r48Var.N(12);
        this.i = r48Var.E();
        kte.a("first_chunk must be 1", r48Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        r48 r48Var = this.f;
        this.d = z ? r48Var.G() : r48Var.C();
        if (this.b == this.h) {
            r48 r48Var2 = this.g;
            this.c = r48Var2.E();
            r48Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? r48Var2.E() - 1 : -1;
        }
        return true;
    }
}
