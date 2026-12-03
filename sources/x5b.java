// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class x5b extends qr4 {
    public final /* synthetic */ k4a b;
    public final /* synthetic */ pi2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5b(pi2 pi2Var, k4a k4aVar, k4a k4aVar2) {
        super(k4aVar);
        this.c = pi2Var;
        this.b = k4aVar2;
    }

    @Override // qr4, k4a
    public final j4a e(long j) {
        j4a e = this.b.e(j);
        m4a m4aVar = e.a;
        long j2 = m4aVar.a;
        long j3 = m4aVar.b;
        long j4 = this.c.b;
        m4a m4aVar2 = new m4a(j2, j3 + j4);
        m4a m4aVar3 = e.b;
        return new j4a(m4aVar2, new m4a(m4aVar3.a, m4aVar3.b + j4));
    }
}
