// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ fkc c;

    public /* synthetic */ zo3(fkc fkcVar, String str) {
        this.c = fkcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                fkcVar.a(str);
                break;
            default:
                pl.e3(new qy8(fkcVar, l59.c(str, pl.M(240.0f), t64.c, 0.75f, null), (byte) 16));
                break;
        }
    }

    public /* synthetic */ zo3(String str, fkc fkcVar) {
        this.b = str;
        this.c = fkcVar;
    }
}
