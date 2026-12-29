// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class x94 implements af6, b77 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x94(int i, gq8 gq8Var, gq8 gq8Var2) {
        this.a = i;
        this.b = gq8Var;
        this.c = gq8Var2;
    }

    @Override // b77
    public final void a(j47 j47Var, int i) {
        ((f77) this.b).S(j47Var, i, this.a, (c77) this.c);
    }

    @Override // af6
    public final void invoke(Object obj) {
        gq8 gq8Var = (gq8) this.b;
        gq8 gq8Var2 = (gq8) this.c;
        fq8 fq8Var = (fq8) obj;
        byte b = this.a;
        fq8Var.k(b);
        fq8Var.B(b, gq8Var, gq8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ x94(f77 f77Var, int i, c77 c77Var) {
        this.b = f77Var;
        this.a = i;
        this.c = c77Var;
    }
}
