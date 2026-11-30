// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ yn1(cv1 cv1Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.presentFragment(cv1.ga(user.id));
                break;
            default:
                cv1Var.Ca(user);
                break;
        }
    }
}
