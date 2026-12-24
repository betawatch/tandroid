// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su7 b;

    public /* synthetic */ vt7(su7 su7Var, byte b) {
        this.a = b;
        this.b = su7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new im7(su7Var, tLObject, (byte) 12));
                break;
            default:
                if (!(tLObject instanceof TLRPC.Updates)) {
                    su7Var.getClass();
                    break;
                } else {
                    su7Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    break;
                }
        }
    }
}
