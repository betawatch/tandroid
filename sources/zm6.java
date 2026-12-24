// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zm6 extends an6 implements kg6 {
    public final ng6 e;
    public final /* synthetic */ px7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm6(px7 px7Var, ng6 ng6Var, b78 b78Var) {
        super(px7Var, b78Var);
        this.f = px7Var;
        this.e = ng6Var;
    }

    @Override // kg6
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        ng6 ng6Var2 = this.e;
        eg6 eg6Var = ng6Var2.m().b;
        if (eg6Var == eg6.a) {
            this.f.h(this.a);
            return;
        }
        eg6 eg6Var2 = null;
        while (eg6Var2 != eg6Var) {
            a(e());
            eg6Var2 = eg6Var;
            eg6Var = ng6Var2.m().b;
        }
    }

    @Override // an6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // an6
    public final boolean d(ng6 ng6Var) {
        return this.e == ng6Var;
    }

    @Override // an6
    public final boolean e() {
        return this.e.m().b.compareTo(eg6.d) >= 0;
    }
}
