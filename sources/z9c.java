// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e97 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ z9c(e97 e97Var, long j, String str, byte b) {
        this.a = b;
        this.b = e97Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        e97 e97Var = this.b;
        switch (b) {
            case 0:
                rt7 f = rt7.f(e97Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(rt7.C1, e97Var, valueOf, str, bool, bool);
                break;
            default:
                gac.h(e97Var, j, str);
                break;
        }
    }
}
