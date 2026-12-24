// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx0 b;

    public /* synthetic */ vx0(wx0 wx0Var, byte b) {
        this.a = b;
        this.b = wx0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wx0 wx0Var = this.b;
        switch (b) {
            case 0:
                by0 by0Var = wx0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    pk7.u1(by0Var.I).b4((TLRPC.TL_updates) tLObject, false);
                }
                bm.g3(new ax0(by0Var, (byte) 16));
                break;
            default:
                bm.g3(new tw0(wx0Var, tLObject, tL_error, (byte) 1));
                break;
        }
    }
}
