// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yg6 extends zg6 implements ja6 {
    public final ma6 e;
    public final /* synthetic */ hr7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg6(hr7 hr7Var, ma6 ma6Var, p08 p08Var) {
        super(hr7Var, p08Var);
        this.f = hr7Var;
        this.e = ma6Var;
    }

    @Override // ja6
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        ma6 ma6Var2 = this.e;
        da6 da6Var = ma6Var2.m().b;
        if (da6Var == da6.a) {
            this.f.h(this.a);
            return;
        }
        da6 da6Var2 = null;
        while (da6Var2 != da6Var) {
            a(e());
            da6Var2 = da6Var;
            da6Var = ma6Var2.m().b;
        }
    }

    @Override // zg6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // zg6
    public final boolean d(ma6 ma6Var) {
        return this.e == ma6Var;
    }

    @Override // zg6
    public final boolean e() {
        return this.e.m().b.compareTo(da6.d) >= 0;
    }
}
