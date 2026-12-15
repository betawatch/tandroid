// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class xd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ xd7(oj7 oj7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.f3(user, oj7Var.m1, true, null);
                break;
            case 1:
                oj7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                oj7Var.getContactsController().a(user);
                break;
        }
    }
}
