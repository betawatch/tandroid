// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vec implements u56, t56 {
    public final /* synthetic */ lfc a;
    public final /* synthetic */ db7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ vec(lfc lfcVar, db7 db7Var, long j, int i) {
        this.a = lfcVar;
        this.b = db7Var;
        this.c = j;
        this.d = i;
    }

    @Override // u56
    public final void a(String str) {
        bm.f3(new rec(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // t56
    public final void k(Exception exc) {
        bm.f3(new je7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
