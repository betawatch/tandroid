// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
