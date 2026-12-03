// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf2 implements mwb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf2 b;

    public /* synthetic */ wf2(xf2 xf2Var, byte b) {
        this.a = b;
        this.b = xf2Var;
    }

    @Override // mwb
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
