// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ xo1(hw1 hw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.presentFragment(hw1.ha(user.id));
                break;
            default:
                hw1Var.Da(user);
                break;
        }
    }
}
