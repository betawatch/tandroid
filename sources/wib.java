// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wib extends sx4 {
    public final /* synthetic */ iga b;
    public final /* synthetic */ nl2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wib(nl2 nl2Var, iga igaVar, iga igaVar2) {
        super(igaVar);
        this.c = nl2Var;
        this.b = igaVar2;
    }

    @Override // sx4, iga
    public final hga f(long j) {
        hga f = this.b.f(j);
        kga kgaVar = f.a;
        long j2 = kgaVar.a;
        long j3 = kgaVar.b;
        long j4 = this.c.b;
        kga kgaVar2 = new kga(j2, j3 + j4);
        kga kgaVar3 = f.b;
        return new hga(kgaVar2, new kga(kgaVar3.a, kgaVar3.b + j4));
    }
}
