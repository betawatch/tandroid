// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs7 b;
    public final /* synthetic */ d1a c;
    public final /* synthetic */ String d;

    public /* synthetic */ yr7(bs7 bs7Var, d1a d1aVar, String str, byte b) {
        this.a = b;
        this.b = bs7Var;
        this.c = d1aVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        d1a d1aVar = this.c;
        bs7 bs7Var = this.b;
        switch (b) {
            case 0:
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bs7Var.a).i(ag6.M0(2131742793, null)).j();
                break;
            case 1:
                bs7Var.getClass();
                d1aVar.dismiss();
                pl.g("@".concat(str));
                c41.b0(bs7Var.a).i(ag6.M0(2131743261, null)).j();
                break;
            case 2:
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bs7Var.a).i(ag6.M0(2131752526, null)).j();
                break;
            default:
                d1aVar.dismiss();
                pl.g(str);
                c41.b0(bs7Var.a).i(ag6.M0(2131746009, null)).j();
                break;
        }
    }
}
