// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ vd7(mj7 mj7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.f3(user, mj7Var.m1, true, null);
                break;
            case 1:
                mj7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                mj7Var.getContactsController().a(user);
                break;
        }
    }
}
