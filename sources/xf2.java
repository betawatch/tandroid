// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf2 implements lwb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf2 b;

    public /* synthetic */ xf2(yf2 yf2Var, byte b) {
        this.a = b;
        this.b = yf2Var;
    }

    @Override // lwb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        yf2 yf2Var = this.b;
        switch (b) {
            case 0:
                fg2 fg2Var = yf2Var.a;
                fg2Var.N1.d();
                fg2Var.dismiss();
                break;
            default:
                fg2 fg2Var2 = yf2Var.a;
                fg2Var2.N1.d();
                fg2Var2.dismiss();
                break;
        }
    }
}
