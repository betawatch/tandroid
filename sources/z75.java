// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z75 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db5 b;

    public /* synthetic */ z75(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        db5 db5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        switch (b) {
            case 0:
                if (updates != null) {
                    ye7.t1(db5Var.n1.a).Z3(updates, false);
                } else {
                    db5Var.getClass();
                }
                hm.c3(new r75(db5Var, (byte) 8));
                break;
            default:
                if (updates != null) {
                    ye7.t1(db5Var.n1.a).Z3(updates, false);
                    break;
                }
                break;
        }
    }
}
