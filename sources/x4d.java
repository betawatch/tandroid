// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x4d implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b5d b;

    public /* synthetic */ x4d(b5d b5dVar, byte b) {
        this.a = b;
        this.b = b5dVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        b5d b5dVar = this.b;
        switch (b) {
            case 0:
                b5dVar.g0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!b5dVar.isFinished && (n7Var = b5dVar.O) != null) {
                    if (user != null) {
                        bm.w1(n7Var);
                        b5dVar.n0(null, user);
                        break;
                    } else {
                        bm.f3(new y4d(b5dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
