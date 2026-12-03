// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf2 implements lwb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf2 b;

    public /* synthetic */ wf2(xf2 xf2Var, byte b) {
        this.a = b;
        this.b = xf2Var;
    }

    @Override // lwb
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
