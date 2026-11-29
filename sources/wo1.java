// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ wo1(zv1 zv1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.presentFragment(zv1.ha(user.id));
                break;
            default:
                zv1Var.Da(user);
                break;
        }
    }
}
