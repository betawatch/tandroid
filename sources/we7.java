// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class we7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ we7(pk7 pk7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.h3(user, pk7Var.m1, true, null);
                break;
            case 1:
                pk7Var.j1.remove(Long.valueOf(user.id));
                break;
            default:
                pk7Var.getContactsController().a(user);
                break;
        }
    }
}
