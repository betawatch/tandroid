// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf2 implements byb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf2 b;

    public /* synthetic */ wf2(xf2 xf2Var, byte b) {
        this.a = b;
        this.b = xf2Var;
    }

    @Override // byb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        xf2 xf2Var = this.b;
        switch (b) {
            case 0:
                eg2 eg2Var = xf2Var.a;
                eg2Var.N1.d();
                eg2Var.dismiss();
                break;
            default:
                eg2 eg2Var2 = xf2Var.a;
                eg2Var2.N1.d();
                eg2Var2.dismiss();
                break;
        }
    }
}
