// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ xo1(bw1 bw1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.presentFragment(bw1.ga(user.id));
                break;
            default:
                bw1Var.Ca(user);
                break;
        }
    }
}
