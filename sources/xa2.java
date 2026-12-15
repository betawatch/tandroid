// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fb2 b;

    public /* synthetic */ xa2(fb2 fb2Var, byte b) {
        this.a = b;
        this.b = fb2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fb2 fb2Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ip1(fb2Var, tL_error, tLObject, (byte) 13));
                break;
            case 1:
                bm.f3(new za2(fb2Var, (byte) 1));
                break;
            default:
                fb2Var.getClass();
                bm.f3(new za2(fb2Var, (byte) 4));
                break;
        }
    }
}
