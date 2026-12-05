// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class xbc implements l36, k36 {
    public final /* synthetic */ ncc a;
    public final /* synthetic */ e97 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ xbc(ncc nccVar, e97 e97Var, long j, int i) {
        this.a = nccVar;
        this.b = e97Var;
        this.c = j;
        this.d = i;
    }

    @Override // l36
    public final void a(String str) {
        pl.e3(new tbc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // k36
    public final void l(Exception exc) {
        pl.e3(new fc7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
