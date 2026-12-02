// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
