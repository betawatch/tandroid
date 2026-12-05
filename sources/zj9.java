// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck9 b;

    public /* synthetic */ zj9(ck9 ck9Var, byte b) {
        this.a = b;
        this.b = ck9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ck9 ck9Var = this.b;
        switch (b) {
            case 0:
                vj9 vj9Var = ck9Var.c;
                if (!vj9Var.k.isEmpty()) {
                    vj9Var.k.clear();
                    vj9Var.p();
                    break;
                }
                break;
            case 1:
                vj9 vj9Var2 = ck9Var.c;
                if (!vj9Var2.l.isEmpty()) {
                    vj9Var2.l.clear();
                    vj9Var2.p();
                    break;
                }
                break;
            case 2:
                vj9 vj9Var3 = ck9Var.c;
                if (!vj9Var3.m.isEmpty()) {
                    vj9Var3.m.clear();
                    vj9Var3.p();
                    break;
                }
                break;
            case 3:
                ck9Var.c.t(uj9.a);
                break;
            case 4:
                ck9Var.c.t(uj9.b);
                break;
            default:
                ck9Var.c.t(uj9.c);
                break;
        }
    }
}
