// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ yq1(wx1 wx1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.presentFragment(wx1.oa(user.id));
                break;
            default:
                wx1Var.Ka(user);
                break;
        }
    }
}
