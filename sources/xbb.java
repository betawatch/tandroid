// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xbb extends us4 {
    public final /* synthetic */ v9a b;
    public final /* synthetic */ jj2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbb(jj2 jj2Var, v9a v9aVar, v9a v9aVar2) {
        super(v9aVar);
        this.c = jj2Var;
        this.b = v9aVar2;
    }

    @Override // us4, v9a
    public final u9a f(long j) {
        u9a f = this.b.f(j);
        x9a x9aVar = f.a;
        long j2 = x9aVar.a;
        long j3 = x9aVar.b;
        long j4 = this.c.b;
        x9a x9aVar2 = new x9a(j2, j3 + j4);
        x9a x9aVar3 = f.b;
        return new u9a(x9aVar2, new x9a(x9aVar3.a, x9aVar3.b + j4));
    }
}
