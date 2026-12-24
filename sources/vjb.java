// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vjb extends ux4 {
    public final /* synthetic */ iha b;
    public final /* synthetic */ pl2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vjb(pl2 pl2Var, iha ihaVar, iha ihaVar2) {
        super(ihaVar);
        this.c = pl2Var;
        this.b = ihaVar2;
    }

    @Override // ux4, iha
    public final hha f(long j) {
        hha f = this.b.f(j);
        kha khaVar = f.a;
        long j2 = khaVar.a;
        long j3 = khaVar.b;
        long j4 = this.c.b;
        kha khaVar2 = new kha(j2, j3 + j4);
        kha khaVar3 = f.b;
        return new hha(khaVar2, new kha(khaVar3.a, khaVar3.b + j4));
    }
}
