// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class zm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn6 b;

    public /* synthetic */ zm6(cn6 cn6Var, byte b) {
        this.a = b;
        this.b = cn6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cn6 cn6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    cq7.w1(cn6Var.e).e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                cn.g3(new h56(cn6Var, tLObject, tL_error, (byte) 19));
                break;
            case 2:
                int i = cn6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        cn.g3(new an6(cn6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7.w1(i).p4(updates.users, false);
                    cq7.w1(i).i4(updates.chats, false);
                    cq7.w1(i).e4(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    cq7.w1(cn6Var.e).e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
