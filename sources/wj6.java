// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;

    public /* synthetic */ wj6(ek6 ek6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    ek6Var.getMessagesController().f4((ezc) tLObject, false);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    ek6Var.getMessagesController().f4((ezc) tLObject, false);
                    break;
                }
                break;
            default:
                if (!(tLObject instanceof x9d)) {
                    ek6Var.getClass();
                    break;
                } else {
                    x9d x9dVar = (x9d) tLObject;
                    ek6Var.getMessagesController().d4(x9dVar.pts, -1, x9dVar.pts_count);
                    break;
                }
        }
    }
}
