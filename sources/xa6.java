// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class xa6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab6 b;

    public /* synthetic */ xa6(ab6 ab6Var, byte b) {
        this.a = b;
        this.b = ab6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ab6 ab6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    ce7.s1(ab6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 1:
                gl.d3(new lt5(ab6Var, tLObject, tL_error, (byte) 15));
                break;
            case 2:
                int i = ab6Var.e;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                        gl.d3(new ya6(ab6Var, (byte) 7));
                        break;
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ce7.s1(i).j4(updates.users, false);
                    ce7.s1(i).c4(updates.chats, false);
                    ce7.s1(i).Y3(updates, false);
                    break;
                }
                break;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ce7.s1(ab6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
        }
    }
}
