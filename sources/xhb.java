// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xhb extends qw4 {
    public final /* synthetic */ sfa b;
    public final /* synthetic */ mk2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xhb(mk2 mk2Var, sfa sfaVar, sfa sfaVar2) {
        super(sfaVar);
        this.c = mk2Var;
        this.b = sfaVar2;
    }

    @Override // qw4, sfa
    public final rfa f(long j) {
        rfa f = this.b.f(j);
        ufa ufaVar = f.a;
        long j2 = ufaVar.a;
        long j3 = ufaVar.b;
        long j4 = this.c.b;
        ufa ufaVar2 = new ufa(j2, j3 + j4);
        ufa ufaVar3 = f.b;
        return new rfa(ufaVar2, new ufa(ufaVar3.a, ufaVar3.b + j4));
    }
}
