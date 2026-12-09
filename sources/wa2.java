// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb2 b;

    public /* synthetic */ wa2(eb2 eb2Var, byte b) {
        this.a = b;
        this.b = eb2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new yo1(eb2Var, tL_error, tLObject, (byte) 16));
                break;
            case 1:
                bm.f3(new ya2(eb2Var, (byte) 1));
                break;
            default:
                eb2Var.getClass();
                bm.f3(new ya2(eb2Var, (byte) 4));
                break;
        }
    }
}
