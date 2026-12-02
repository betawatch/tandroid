// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wc6 extends xc6 implements h66 {
    public final k66 e;
    public final /* synthetic */ cn7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc6(cn7 cn7Var, k66 k66Var, kv7 kv7Var) {
        super(cn7Var, kv7Var);
        this.f = cn7Var;
        this.e = k66Var;
    }

    @Override // h66
    public final void b(k66 k66Var, a66 a66Var) {
        k66 k66Var2 = this.e;
        b66 b66Var = k66Var2.m().b;
        if (b66Var == b66.a) {
            this.f.h(this.a);
            return;
        }
        b66 b66Var2 = null;
        while (b66Var2 != b66Var) {
            a(e());
            b66Var2 = b66Var;
            b66Var = k66Var2.m().b;
        }
    }

    @Override // xc6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // xc6
    public final boolean d(k66 k66Var) {
        return this.e == k66Var;
    }

    @Override // xc6
    public final boolean e() {
        return this.e.m().b.compareTo(b66.d) >= 0;
    }
}
