// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xz0 {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final m88 f;
    public final m88 g;
    public int h;
    public int i;

    public xz0(m88 m88Var, m88 m88Var2, boolean z) {
        this.g = m88Var;
        this.f = m88Var2;
        this.e = z;
        m88Var2.N(12);
        this.a = m88Var2.E();
        m88Var.N(12);
        this.i = m88Var.E();
        gze.a("first_chunk must be 1", m88Var.m() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        m88 m88Var = this.f;
        this.d = z ? m88Var.G() : m88Var.C();
        if (this.b == this.h) {
            m88 m88Var2 = this.g;
            this.c = m88Var2.E();
            m88Var2.O(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? m88Var2.E() - 1 : -1;
        }
        return true;
    }
}
