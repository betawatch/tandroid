// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class zc6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd6 b;

    public /* synthetic */ zc6(cd6 cd6Var, byte b) {
        this.a = b;
        this.b = cd6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cd6 cd6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    fg7.s1(cd6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                gl.d3(new uv5(this.b, tLObject, tL_error, false, (byte) 14));
                break;
            case 2:
                int i = cd6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        gl.d3(new ad6(cd6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    fg7.s1(i).j4(updates.users, false);
                    fg7.s1(i).c4(updates.chats, false);
                    fg7.s1(i).Y3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    fg7.s1(cd6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
