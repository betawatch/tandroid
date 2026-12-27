// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class yj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ yj7(wp7 wp7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.k3(user, wp7Var.p1, true, null);
                break;
            case 1:
                wp7Var.m1.remove(Long.valueOf(user.id));
                break;
            default:
                wp7Var.getContactsController().a(user);
                break;
        }
    }
}
