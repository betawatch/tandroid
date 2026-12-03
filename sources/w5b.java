// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w5b extends or4 {
    public final /* synthetic */ j4a b;
    public final /* synthetic */ oi2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5b(oi2 oi2Var, j4a j4aVar, j4a j4aVar2) {
        super(j4aVar);
        this.c = oi2Var;
        this.b = j4aVar2;
    }

    @Override // or4, j4a
    public final i4a e(long j) {
        i4a e = this.b.e(j);
        l4a l4aVar = e.a;
        long j2 = l4aVar.a;
        long j3 = l4aVar.b;
        long j4 = this.c.b;
        l4a l4aVar2 = new l4a(j2, j3 + j4);
        l4a l4aVar3 = e.b;
        return new i4a(l4aVar2, new l4a(l4aVar3.a, l4aVar3.b + j4));
    }
}
