// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class w94 implements we6, t57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w94(int i, oo8 oo8Var, oo8 oo8Var2) {
        this.a = i;
        this.b = oo8Var;
        this.c = oo8Var2;
    }

    @Override // t57
    public final void a(c37 c37Var, int i) {
        ((x57) this.b).S(c37Var, i, this.a, (u57) this.c);
    }

    @Override // we6
    public final void invoke(Object obj) {
        oo8 oo8Var = (oo8) this.b;
        oo8 oo8Var2 = (oo8) this.c;
        no8 no8Var = (no8) obj;
        byte b = this.a;
        no8Var.k(b);
        no8Var.B(b, oo8Var, oo8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w94(x57 x57Var, int i, u57 u57Var) {
        this.b = x57Var;
        this.a = i;
        this.c = u57Var;
    }
}
