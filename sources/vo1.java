// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
