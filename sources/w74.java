// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class w74 implements mb6, e37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w74(int i, ml8 ml8Var, ml8 ml8Var2) {
        this.a = i;
        this.b = ml8Var;
        this.c = ml8Var2;
    }

    @Override // e37
    public final void a(l07 l07Var, int i) {
        ((i37) this.b).S(l07Var, i, this.a, (f37) this.c);
    }

    @Override // mb6
    public final void invoke(Object obj) {
        ml8 ml8Var = (ml8) this.b;
        ml8 ml8Var2 = (ml8) this.c;
        ll8 ll8Var = (ll8) obj;
        byte b = this.a;
        ll8Var.k(b);
        ll8Var.A(b, ml8Var, ml8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w74(i37 i37Var, int i, f37 f37Var) {
        this.b = i37Var;
        this.a = i;
        this.c = f37Var;
    }
}
