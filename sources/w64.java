// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w64 implements ha6, t17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w64(int i, mj8 mj8Var, mj8 mj8Var2) {
        this.a = i;
        this.b = mj8Var;
        this.c = mj8Var2;
    }

    @Override // t17
    public final void a(cz6 cz6Var, int i) {
        ((x17) this.b).S(cz6Var, i, this.a, (u17) this.c);
    }

    @Override // ha6
    public final void invoke(Object obj) {
        mj8 mj8Var = (mj8) this.b;
        mj8 mj8Var2 = (mj8) this.c;
        lj8 lj8Var = (lj8) obj;
        byte b = this.a;
        lj8Var.f(b);
        lj8Var.A(b, mj8Var, mj8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w64(x17 x17Var, int i, u17 u17Var) {
        this.b = x17Var;
        this.a = i;
        this.c = u17Var;
    }
}
