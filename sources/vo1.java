// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ vo1(gw1 gw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.presentFragment(gw1.da(user.id));
                break;
            default:
                gw1Var.za(user);
                break;
        }
    }
}
