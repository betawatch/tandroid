// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st7 b;

    public /* synthetic */ ws7(st7 st7Var, byte b) {
        this.a = b;
        this.b = st7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new yj7(st7Var, tLObject, (byte) 21));
                break;
            default:
                if (!(tLObject instanceof ezc)) {
                    st7Var.getClass();
                    break;
                } else {
                    st7Var.getMessagesController().f4((ezc) tLObject, false);
                    break;
                }
        }
    }
}
