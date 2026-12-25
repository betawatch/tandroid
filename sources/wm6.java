// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wm6 extends xm6 implements hg6 {
    public final kg6 e;
    public final /* synthetic */ bx7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm6(bx7 bx7Var, kg6 kg6Var, n68 n68Var) {
        super(bx7Var, n68Var);
        this.f = bx7Var;
        this.e = kg6Var;
    }

    @Override // hg6
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        kg6 kg6Var2 = this.e;
        bg6 bg6Var = kg6Var2.m().b;
        if (bg6Var == bg6.a) {
            this.f.h(this.a);
            return;
        }
        bg6 bg6Var2 = null;
        while (bg6Var2 != bg6Var) {
            a(e());
            bg6Var2 = bg6Var;
            bg6Var = kg6Var2.m().b;
        }
    }

    @Override // xm6
    public final void c() {
        this.e.m().b(this);
    }

    @Override // xm6
    public final boolean d(kg6 kg6Var) {
        return this.e == kg6Var;
    }

    @Override // xm6
    public final boolean e() {
        return this.e.m().b.compareTo(bg6.d) >= 0;
    }
}
