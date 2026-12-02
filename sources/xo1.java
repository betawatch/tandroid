// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
