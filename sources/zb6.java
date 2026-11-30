// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zb6 extends ac6 implements k56 {
    public final n56 e;
    public final /* synthetic */ cm7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb6(cm7 cm7Var, n56 n56Var, fu7 fu7Var) {
        super(cm7Var, fu7Var);
        this.f = cm7Var;
        this.e = n56Var;
    }

    @Override // k56
    public final void b(n56 n56Var, d56 d56Var) {
        n56 n56Var2 = this.e;
        e56 e56Var = n56Var2.m().b;
        if (e56Var == e56.a) {
            this.f.h(this.a);
            return;
        }
        e56 e56Var2 = null;
        while (e56Var2 != e56Var) {
            a(e());
            e56Var2 = e56Var;
            e56Var = n56Var2.m().b;
        }
    }

    @Override // ac6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // ac6
    public final boolean d(n56 n56Var) {
        return this.e == n56Var;
    }

    @Override // ac6
    public final boolean e() {
        return this.e.m().b.compareTo(e56.d) >= 0;
    }
}
