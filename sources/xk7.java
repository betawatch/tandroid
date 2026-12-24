// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class xk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ xk7(pq7 pq7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.j3(user, pq7Var.p1, true, null);
                break;
            case 1:
                pq7Var.m1.remove(Long.valueOf(user.id));
                break;
            default:
                pq7Var.getContactsController().a(user);
                break;
        }
    }
}
