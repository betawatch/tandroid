// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd6 b;

    public /* synthetic */ vd6(yd6 yd6Var, byte b) {
        this.a = b;
        this.b = yd6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        yd6 yd6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    ah7.s1(yd6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                pl.e3(new qw5(this.b, tLObject, tL_error, false, (byte) 14));
                break;
            case 2:
                int i = yd6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        pl.e3(new wd6(yd6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ah7.s1(i).k4(updates.users, false);
                    ah7.s1(i).d4(updates.chats, false);
                    ah7.s1(i).Z3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ah7.s1(yd6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
