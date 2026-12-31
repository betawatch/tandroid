// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final h48 f;
    public final h48 g;
    public int h;
    public int i;

    public xz0(h48 h48Var, h48 h48Var2, boolean z) {
        this.g = h48Var;
        this.f = h48Var2;
        this.e = z;
        h48Var2.N(12);
        this.a = h48Var2.E();
        h48Var.N(12);
        this.i = h48Var.E();
        lwh.a("first_chunk must be 1", h48Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        h48 h48Var = this.f;
        this.d = z ? h48Var.G() : h48Var.C();
        if (this.b == this.h) {
            h48 h48Var2 = this.g;
            this.c = h48Var2.E();
            h48Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? h48Var2.E() - 1 : -1;
        }
        return true;
    }
}
