// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xkc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ whb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ xkc(whb whbVar, int i, long j) {
        this.b = whbVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        whb whbVar = this.b;
        switch (b) {
            case 0:
                zkc zkcVar = (zkc) whbVar.c;
                String str = jhc.a;
                kb3 kb3Var = ((u74) zkcVar).a.s;
                tj R = kb3Var.R((z27) kb3Var.d.e);
                kb3Var.V(R, 1018, new gb3(R, i, j));
                break;
            default:
                zkc zkcVar2 = (zkc) whbVar.c;
                String str2 = jhc.a;
                kb3 kb3Var2 = ((u74) zkcVar2).a.s;
                tj R2 = kb3Var2.R((z27) kb3Var2.d.e);
                kb3Var2.V(R2, 1021, new gb3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ xkc(whb whbVar, long j, int i) {
        this.b = whbVar;
        this.c = j;
        this.d = i;
    }
}
