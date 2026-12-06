// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                gw1Var.presentFragment(gw1.ga(user.id));
                break;
            default:
                gw1Var.Ca(user);
                break;
        }
    }
}
