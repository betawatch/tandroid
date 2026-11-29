// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class z2b extends zp4 {
    public final /* synthetic */ s1a b;
    public final /* synthetic */ gi2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2b(gi2 gi2Var, s1a s1aVar, s1a s1aVar2) {
        super(s1aVar);
        this.c = gi2Var;
        this.b = s1aVar2;
    }

    @Override // zp4, s1a
    public final r1a e(long j) {
        r1a e = this.b.e(j);
        u1a u1aVar = e.a;
        long j2 = u1aVar.a;
        long j3 = u1aVar.b;
        long j4 = this.c.b;
        u1a u1aVar2 = new u1a(j2, j3 + j4);
        u1a u1aVar3 = e.b;
        return new r1a(u1aVar2, new u1a(u1aVar3.a, u1aVar3.b + j4));
    }
}
