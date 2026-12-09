// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xcc implements w46, v46 {
    public final /* synthetic */ ndc a;
    public final /* synthetic */ pa7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ xcc(ndc ndcVar, pa7 pa7Var, long j, int i) {
        this.a = ndcVar;
        this.b = pa7Var;
        this.c = j;
        this.d = i;
    }

    @Override // w46
    public final void a(String str) {
        bm.f3(new tcc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // v46
    public final void l(Exception exc) {
        bm.f3(new sd7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
