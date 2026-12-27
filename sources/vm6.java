// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym6 b;

    public /* synthetic */ vm6(ym6 ym6Var, byte b) {
        this.a = b;
        this.b = ym6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ym6 ym6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    kq7.w1(ym6Var.e).f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                an.h3(new c56(ym6Var, tLObject, tL_error, (byte) 19));
                break;
            case 2:
                int i = ym6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        an.h3(new wm6(ym6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7.w1(i).q4(updates.users, false);
                    kq7.w1(i).j4(updates.chats, false);
                    kq7.w1(i).f4(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    kq7.w1(ym6Var.e).f4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
