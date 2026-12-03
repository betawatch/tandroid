// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
