// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xc6 extends yc6 implements i66 {
    public final l66 e;
    public final /* synthetic */ cn7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc6(cn7 cn7Var, l66 l66Var, jv7 jv7Var) {
        super(cn7Var, jv7Var);
        this.f = cn7Var;
        this.e = l66Var;
    }

    @Override // i66
    public final void b(l66 l66Var, b66 b66Var) {
        l66 l66Var2 = this.e;
        c66 c66Var = l66Var2.m().b;
        if (c66Var == c66.a) {
            this.f.h(this.a);
            return;
        }
        c66 c66Var2 = null;
        while (c66Var2 != c66Var) {
            a(e());
            c66Var2 = c66Var;
            c66Var = l66Var2.m().b;
        }
    }

    @Override // yc6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // yc6
    public final boolean d(l66 l66Var) {
        return this.e == l66Var;
    }

    @Override // yc6
    public final boolean e() {
        return this.e.m().b.compareTo(c66.d) >= 0;
    }
}
